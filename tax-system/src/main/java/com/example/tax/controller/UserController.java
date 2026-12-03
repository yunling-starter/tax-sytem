package com.example.tax.controller;

import com.example.tax.entity.SysUser;
import com.example.tax.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理(仅管理员可用)
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private SysUserMapper userMapper;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("users", userMapper.listAll());
        return "user_list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "user_form";
    }

    @PostMapping("/add")
    public String add(SysUser user) {
        user.setStatus(1);
        userMapper.insert(user);
        return "redirect:/user/list";
    }

    @GetMapping("/edit")
    public String editPage(@RequestParam Long id, Model model) {
        model.addAttribute("user", userMapper.findById(id));
        return "user_form";
    }

    @PostMapping("/update")
    public String update(SysUser user) {
        userMapper.update(user);
        return "redirect:/user/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Long id) {
        userMapper.deleteById(id);
        return "redirect:/user/list";
    }
}
