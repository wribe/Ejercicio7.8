package com.example.carmen;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CursoService {
    @Autowired
    CursoRepository cursoRepository;

    private final Integer pageSize = 10;

    public List<Curso> getCursosPaginados(Integer pageNum) {
        Pageable paging = PageRequest.of(pageNum, pageSize, Sort.by("nombre"));
        Page<Curso> pagedResult = cursoRepository.findAll(paging);
        if (pagedResult.hasContent())
            return pagedResult.getContent();
        else
            return null;
    }

    public int getTotalPaginas() {
        Pageable paging = PageRequest.of(0, pageSize, Sort.by("nombre"));
        Page<Curso> pagedResult = cursoRepository.findAll(paging);
        return pagedResult.getTotalPages();
    }
}
