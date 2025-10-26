package com.example.ejb.spec;

import java.util.function.Supplier;

@FunctionalInterface
public interface BusinessRule<T> {

    boolean isValid(T t);
    
    default void validate(T t, Supplier<? extends RuntimeException> ex) { 
        if (!isValid(t)) throw ex.get(); 
    }
    
    default BusinessRule<T> and(BusinessRule<T> other) { 
        return t -> this.isValid(t) && other.isValid(t); 
    }
    
    default BusinessRule<T> or(BusinessRule<T> other) { 
        return t -> this.isValid(t) || other.isValid(t); 
    }
    
    default BusinessRule<T> not() { 
        return t -> !this.isValid(t); 
    }
}