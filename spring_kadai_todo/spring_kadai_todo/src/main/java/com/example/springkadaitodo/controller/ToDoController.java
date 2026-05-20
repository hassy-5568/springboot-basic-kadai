package com.example.springkadaitodo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.springkadaitodo.entity.ToDo;
import com.example.springkadaitodo.service.ToDoService;

@Controller
public class ToDoController {

    private final ToDoService toDoService;

    // データの仲介役（Service）をいつでも使えるように準備する設定
    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    @GetMapping("/todo")
    public String index(Model model) {
        // 1. ServiceからToDoリストを全件取得する
        List<ToDo> todos = toDoService.getAllToDos();
        
        // 2. 取ってきたリストを「todoList」という名前で画面（HTML）に送る
        model.addAttribute("todoList", todos);
        
        // 3. 表示するHTMLファイル名「todoView.html」を指定する
        return "todoView";
    }
}