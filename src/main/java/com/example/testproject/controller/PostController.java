package com.example.testproject.controller;

import com.example.testproject.dto.EditForm;
import com.example.testproject.entity.ItemEntity;
import com.example.testproject.entity.UserEntity;
import com.example.testproject.service.PostService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;
    @GetMapping("/main")
    public String showMainPage(HttpSession session, Model model) {
        UserEntity loginUser = (UserEntity) session.getAttribute("loginUser");
        if (loginUser != null) {
            model.addAttribute("username", loginUser.getUsername());
        }
        return "main";
    }

    @GetMapping("/list")
    public String showListPage(Model model) {
        List<ItemEntity> postList = postService.findAllPosts();
        model.addAttribute("postList", postList);
        return "list";
    }

    @GetMapping("/add")
    public String showAddPage(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            //編集ページ
            ItemEntity post = postService.findPostById(id).get();
            model.addAttribute("post", post);
            model.addAttribute("mode", "edit");
            model.addAttribute("title", "modifyPage");
        } else {
            //追加ページ
            model.addAttribute("mode", "add");
            model.addAttribute("title", "createPage");
            model.addAttribute("post", new ItemEntity());
        }
        return "add";
    }

    @PostMapping("/post/edit")
    public String handleEdit(EditForm editForm, Model model) {
        postService.updatePost(editForm);
        model.addAttribute("message", "修正されました");
        return "redirect:/list";
    }

    @PostMapping("/post/add")
    public String handleAdd(Model model, EditForm editForm, HttpSession session) {
        //ログインチェック
        UserEntity loginUser = (UserEntity) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        postService.addPost(editForm, loginUser);

        return "redirect:/list";
    }

    @GetMapping("/detail/{id}")
    public String showDetailPage(@PathVariable Long id, Model model) {
        ItemEntity post = postService.findPostById(id).get();
        model.addAttribute("post", post);
        return "detail";
    }

    @GetMapping("/post/delete/{id}")
    public String handleDeletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return "redirect:/list";
    }


}
