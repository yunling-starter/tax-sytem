package com.example.tax.config;

import com.example.tax.mapper.TaxpayerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import javax.servlet.http.HttpSession;

/** 给所有页面模型注入顶栏需要的全局数据 */
@ControllerAdvice
public class GlobalModelAdvice {

    @Autowired
    private TaxpayerMapper taxpayerMapper;

    @ModelAttribute
    public void globalAttributes(HttpSession session, org.springframework.ui.Model model) {
        // 登录页不需要顶栏数据
        if (session.getAttribute("loginUser") == null) return;
        model.addAttribute("taxpayers", taxpayerMapper.list(null));
    }
}
