package org.pancakelab.cafe.converter;

public interface Converter<F, T>{

    T convert(F original);
}
