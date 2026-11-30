package com.vinicius.cursospring.services;

import com.vinicius.cursospring.entities.Product;
import com.vinicius.cursospring.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository; //Injeção de dependência por atributo

    //Melhoria: Usar injeção de dependência por construtor (Boa prática)

    public List<Product> findAll(){
        return repository.findAll();
    }

    public Product findById(Long id){
        /* Optional: Classe que funcina como um recipiente (Pode conter um obj ou estar vazio)
        * Caso o usuário exista, contém o obj. Caso não, retorna Optional.empty()
        * Problema: Buscar usuário que não existe lançará uma exceção NoSuchElementException. Pode resultar um uma resposta HTTP 500 (erro no servidor)
        * */
        Optional<Product> obj = repository.findById(id);
        return obj.get(); //Acessa o obj que está dentro do Optional

        //Melhoria: Trocar o Optional para uma Exception (orElseThrow). Adicionar validação
    }
}
