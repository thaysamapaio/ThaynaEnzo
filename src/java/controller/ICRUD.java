package controller;

import java.util.List;

public interface ICRUD<T> {
    void     gravar(T obj)  throws Exception;
    void     alterar(T obj) throws Exception;
    void     remover(T obj) throws Exception;
    List<T>  listar()       throws Exception;
}
