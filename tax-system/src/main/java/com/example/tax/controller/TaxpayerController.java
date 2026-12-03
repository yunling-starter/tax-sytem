package com.example.tax.controller;

import com.example.tax.entity.Taxpayer;
import com.example.tax.mapper.TaxpayerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 纳税人信息管理
 */
@Controller
@RequestMapping("/taxpayer")
public class TaxpayerController {

    @Autowired
    private TaxpayerMapper taxpayerMapper;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("list", taxpayerMapper.list(keyword));
        model.addAttribute("keyword", keyword);
        return "taxpayer_list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "taxpayer_form";
    }

    @PostMapping("/add")
    public String add(Taxpayer taxpayer) {
        taxpayerMapper.insert(taxpayer);
        return "redirect:/taxpayer/list";
    }

    @GetMapping("/edit")
    public String editPage(@RequestParam Long id, Model model) {
        model.addAttribute("taxpayer", taxpayerMapper.findById(id));
        return "taxpayer_form";
    }

    @PostMapping("/update")
    public String update(Taxpayer taxpayer) {
        taxpayerMapper.update(taxpayer);
        return "redirect:/taxpayer/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Long id) {
        taxpayerMapper.deleteById(id);
        return "redirect:/taxpayer/list";
    }
}
