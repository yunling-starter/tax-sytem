package com.example.tax.controller;

import com.example.tax.entity.SysUser;
import com.example.tax.entity.TaxDeclare;
import com.example.tax.mapper.TaxDeclareMapper;
import com.example.tax.mapper.TaxpayerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 税务申报: 业务录入 + 多条件查询
 */
@Controller
@RequestMapping("/declare")
public class DeclareController {

    @Autowired
    private TaxDeclareMapper declareMapper;
    @Autowired
    private TaxpayerMapper taxpayerMapper;

    /** 申报查询列表(支持条件筛选) */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String taxpayerName,
                       @RequestParam(required = false) String declareType,
                       @RequestParam(required = false) String status,
                       Model model) {
        model.addAttribute("list", declareMapper.query(taxpayerName, declareType, status));
        model.addAttribute("taxpayerName", taxpayerName);
        model.addAttribute("declareType", declareType);
        model.addAttribute("status", status);
        return "declare_list";
    }

    /** 新增申报页: 自动带出全局纳税人/所属期 */
    @GetMapping("/add")
    public String addPage(Model model, HttpSession session) {
        model.addAttribute("taxpayers", taxpayerMapper.list(null));
        // 自动带出全局上下文
        Long ctxTpId = (Long) session.getAttribute("ctxTaxpayerId");
        String ctxPeriod = (String) session.getAttribute("ctxPeriod");
        if (ctxTpId != null) model.addAttribute("defaultTaxpayerId", ctxTpId);
        if (ctxPeriod != null) model.addAttribute("defaultPeriod", ctxPeriod);
        return "declare_form";
    }

    /** 保存新增 */
    @PostMapping("/add")
    public String add(TaxDeclare declare, HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        if (user != null) declare.setOperator(user.getUsername());
        declareMapper.insert(declare);
        return "redirect:/declare/list";
    }

    /** 编辑页 */
    @GetMapping("/edit")
    public String editPage(@RequestParam Long id, Model model) {
        model.addAttribute("declare", declareMapper.findById(id));
        model.addAttribute("taxpayers", taxpayerMapper.list(null));
        return "declare_form";
    }

    /** 更新 */
    @PostMapping("/update")
    public String update(TaxDeclare declare) {
        declareMapper.update(declare);
        return "redirect:/declare/list";
    }

    /** 删除 */
    @GetMapping("/delete")
    public String delete(@RequestParam Long id) {
        declareMapper.deleteById(id);
        return "redirect:/declare/list";
    }

    /** 状态流转: 待申报 -> 已申报 -> 已缴纳 */
    @GetMapping("/changeStatus")
    public String changeStatus(@RequestParam Long id, @RequestParam String status) {
        declareMapper.updateStatus(id, status);
        return "redirect:/declare/list";
    }

    /** 导出CSV */
    @GetMapping("/export")
    public void exportCsv(@RequestParam(required = false) String taxpayerName,
                         @RequestParam(required = false) String declareType,
                         @RequestParam(required = false) String status,
                         javax.servlet.http.HttpServletResponse response) throws java.io.IOException {
        java.util.List<TaxDeclare> list = declareMapper.query(taxpayerName, declareType, status);
        response.setContentType("text/csv;charset=GBK");
        response.setHeader("Content-Disposition", "attachment;filename=declare.csv");
        java.io.PrintWriter w = response.getWriter();
        w.println("ID,纳税人,税种,所属期,应纳税额,已缴税额,状态,录入人,录入时间");
        for (TaxDeclare d : list) {
            w.println(String.format("%d,%s,%s,%s,%s,%s,%s,%s,%s",
                d.getId(), d.getTaxpayerName(), d.getDeclareType(), d.getPeriod(),
                d.getShouldTax(), d.getPaidTax(), d.getStatus(), d.getOperator(),
                d.getCreateTime() == null ? "" : new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(d.getCreateTime())));
        }
        w.flush();
    }
}
