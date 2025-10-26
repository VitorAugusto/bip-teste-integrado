package com.example.ejb.service;

import com.example.ejb.api.BeneficioInternalService;
import com.example.ejb.models.Beneficio;
import com.example.ejb.spec.BeneficioSpecs;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Stateless
public class BeneficioEjbService implements BeneficioInternalService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Beneficio findById(Long id) { return em.find(Beneficio.class, id); }

    @Override
    public List<Beneficio> findAll() {
        return em.createQuery("select b from Beneficio b", Beneficio.class).getResultList();
    }

    @Override
    @Transactional(Transactional.TxType.REQUIRED)
    public Beneficio create(Beneficio b) { em.persist(b); return b; }

    @Override
    @Transactional(Transactional.TxType.REQUIRED)
    public Beneficio update(Beneficio b) { return em.merge(b); }

    @Override
    @Transactional(Transactional.TxType.REQUIRED)
    public void delete(Long id) {
        Beneficio x = em.find(Beneficio.class, id, LockModeType.OPTIMISTIC);
        if (x != null) em.remove(x);
    }

    @Override
    @Transactional(Transactional.TxType.REQUIRED)
    public Beneficio atualizarValorAtomicamente(Long id, BigDecimal novoValor) {
        BeneficioSpecs.valorPositivo().validate(novoValor, () -> new IllegalArgumentException("Valor inválido"));
        Beneficio b = em.find(Beneficio.class, id, LockModeType.OPTIMISTIC_FORCE_INCREMENT);
        if (b == null) throw new EntityNotFoundException("Benefício " + id + " não encontrado");
        BeneficioSpecs.ativo().validate(b, () -> new IllegalStateException("Benefício inativo"));
        b.setValor(novoValor);
        return b;
    }

    @Override
    @Transactional(Transactional.TxType.REQUIRED)
    public void transferirValor(Long origemId, Long destinoId, BigDecimal valor) {
        BeneficioSpecs.origemDestinoDiferentes().validate(new Long[]{origemId, destinoId}, () -> new IllegalArgumentException("Origem/Destino inválidos"));
        BeneficioSpecs.valorPositivo().validate(valor, () -> new IllegalArgumentException("Valor inválido"));
        Beneficio origem  = em.find(Beneficio.class, origemId,  LockModeType.OPTIMISTIC_FORCE_INCREMENT);
        Beneficio destino = em.find(Beneficio.class, destinoId, LockModeType.OPTIMISTIC_FORCE_INCREMENT);
        if (origem == null)  throw new EntityNotFoundException("Benefício origem " + origemId + " não encontrado");
        if (destino == null) throw new EntityNotFoundException("Benefício destino " + destinoId + " não encontrado");
        BeneficioSpecs.ativo().validate(origem,  () -> new IllegalStateException("Origem inativa"));
        BeneficioSpecs.ativo().validate(destino, () -> new IllegalStateException("Destino inativa"));
        BigDecimal so = origem.getValor() == null ? BigDecimal.ZERO : origem.getValor();
        BigDecimal sd = destino.getValor()== null ? BigDecimal.ZERO : destino.getValor();
        BeneficioSpecs.saldoSuficiente().validate(new BeneficioSpecs.OperacaoFinanceira(so, valor), () -> new IllegalStateException("Saldo insuficiente"));
        origem.setValor(so.subtract(valor));
        destino.setValor(sd.add(valor));
    }
}