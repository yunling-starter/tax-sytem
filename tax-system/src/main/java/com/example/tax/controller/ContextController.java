package com.example.tax.controller;

import com.example.tax.entity.TaxDeclare;
import com.example.tax.entity.Taxpayer;
import com.example.tax.mapper.TaxDeclareMapper;
import com.example.tax.mapper.TaxpayerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 全局上下文: 顶栏纳税人/所属期切换 */
@Controller
public class ContextController {

    @Autowired
    private TaxpayerMapper taxpayerMapper;
    @Autowired
    private TaxDeclareMapper declareMapper;

    /** 切换纳税人 */
    @GetMapping("/ctx/taxpayer")
    public String switchTaxpayer(@RequestParam Long id, HttpSession session) {
        session.setAttribute("ctxTaxpayerId", id);
        Taxpayer t = taxpayerMapper.findById(id);
        session.setAttribute("ctxTaxpayerName", t == null ? "" : t.getTaxpayerName());
        String back = (String) session.getAttribute("backUrl");
        return "redirect:" + (back != null ? back : "/index");
    }

    /** 切换所属期 */
    @GetMapping("/ctx/period")
    public String switchPeriod(@RequestParam String period, HttpSession session) {
        session.setAttribute("ctxPeriod", period);
        String back = (String) session.getAttribute("backUrl");
        return "redirect:" + (back != null ? back : "/index");
    }
}
