package com.example.tax.controller;

import com.example.tax.entity.TaxType;
import com.example.tax.mapper.TaxTypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/taxType")
public class TaxTypeController {

    @Autowired
    private TaxTypeMapper taxTypeMapper;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("list", taxTypeMapper.listAll());
        return "tax_type_list";
    }

    @GetMapping("/add")
    public String addPage() { return "tax_type_form"; }

    @PostMapping("/add")
    public String add(TaxType type) {
        taxTypeMapper.insert(type);
        return "redirect:/taxType/list";
    }

    @GetMapping("/edit")
    public String editPage(@RequestParam Integer id, Model model) {
        model.addAttribute("type", taxTypeMapper.findById(id));
        return "tax_type_form";
    }

    @PostMapping("/update")
    public String update(TaxType type) {
        taxTypeMapper.update(type);
        return "redirect:/taxType/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Integer id) {
        taxTypeMapper.deleteById(id);
        return "redirect:/taxType/list";
    }
}
