package com.bn.categories.services;

import com.bn.categories.models.CategoriaModel;
import com.bn.categories.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CategoriaModel> findAll(){
        return categoriaRepository.findAll();
    }

    public Optional<CategoriaModel> procurarPorId(Long id){
        return categoriaRepository.findById(id);
    }

    public CategoriaModel criarCategoria(CategoriaModel categoriaModel){
        return categoriaRepository.save(categoriaModel);
    }

    /*
    public CategoriaModel autalizarCategoria(Long id, CategoriaModel categoriaModel){
        CategoriaModel categoria = categoriaRepository.findById(id).get();
        categoria.setNome(categoriaModel.getNome());

        return categoriaRepository.save(categoria);
    }
    */

    public void deletarCategoria(Long id){
        categoriaRepository.deleteById(id);
    }
}
