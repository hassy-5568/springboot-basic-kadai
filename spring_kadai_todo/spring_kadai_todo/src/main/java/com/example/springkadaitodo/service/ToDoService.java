package com.example.springkadaitodo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springkadaitodo.entity.ToDo;
import com.example.springkadaitodo.repository.ToDoRepository;

@Service
public class ToDoService {
    
    private final ToDoRepository toDoRepository;

    // データの倉庫番（Repository）をいつでも使えるように準備する設定
    public ToDoService(ToDoRepository toDoRepository) {
        this.toDoRepository = toDoRepository;
    }

    // ToDo全件をリストとして取得するメソッド
    public List<ToDo> getAllToDos() {
        return toDoRepository.findAll();
    }
}