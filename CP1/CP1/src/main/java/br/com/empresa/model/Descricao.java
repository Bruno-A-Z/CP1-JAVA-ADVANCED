package br.com.empresa.model;

import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Descricao {
        String descricao();
}

