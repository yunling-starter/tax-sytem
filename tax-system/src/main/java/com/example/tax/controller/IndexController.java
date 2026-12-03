package com.example.tax.controller;

import com.example.tax.entity.SysUser;
import com.example.tax.entity.TaxDeclare;
import com.example.tax.mapper.SysUserMapper;
import com.example.tax.mapper.TaxDeclareMapper;
import com.example.tax.mapper.TaxpayerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

@Controller
public class IndexController {

    @Autowired
    private SysUserMapper userMapper;
    @Autowired
    private TaxDeclareMapper declareMapper;
    @Autowired
    private TaxpayerMapper taxpayerMapper;

    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String username,
                         @RequestParam String password,
                         HttpSession session,
                         Model model) {
        // 简单登录失败锁定: 5次锁定5分钟
        long now = System.currentTimeMillis();
        Integer failCount = (Integer) session.getAttribute("failCount");
        Long lockUntil = (Long) session.getAttribute("lockUntil");
        if (lockUntil != null && now < lockUntil) {
            long sec = (lockUntil - now) / 1000;
            model.addAttribute("error", "失败次数过多,请" + sec + "秒后再试!");
            return "login";
        }
        SysUser user = userMapper.findByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            int cnt = (failCount == null ? 0 : failCount) + 1;
            session.setAttribute("failCount", cnt);
            if (cnt >= 5) {
                session.setAttribute("lockUntil", now + 5 * 60 * 1000L);
                session.setAttribute("failCount", 0);
                model.addAttribute("error", "连续失败5次,账号锁定5分钟!");
            } else {
                model.addAttribute("error", "账号或密码错误! 已失败" + cnt + "次,5次将锁定");
            }
            return "login";
        }
        session.removeAttribute("failCount");
        session.removeAttribute("lockUntil");
        session.setAttribute("loginUser", user);
        // 默认上下文: 第一个纳税人 + 当前年月
        java.util.List<com.example.tax.entity.Taxpayer> list = taxpayerMapper.list(null);
        if (list != null && !list.isEmpty()) {
            session.setAttribute("ctxTaxpayerId", list.get(0).getId());
            session.setAttribute("ctxTaxpayerName", list.get(0).getTaxpayerName());
        }
        java.time.LocalDate today = java.time.LocalDate.now();
        session.setAttribute("ctxPeriod", today.getYear() + "-" + String.format("%02d", today.getMonthValue()));
        return "redirect:/index";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping({"/index", "/"})
    public String index(HttpSession session, Model model) {
        model.addAttribute("sum", declareMapper.summary());
        model.addAttribute("byType", declareMapper.countByType());
        model.addAttribute("byStatus", declareMapper.countByStatus());
        // 待办: 待申报+已申报的记录
        List<TaxDeclare> todos = declareMapper.query(null, null, "待申报");
        model.addAttribute("todos", todos);
        // 顶栏纳税人下拉
        model.addAttribute("taxpayers", taxpayerMapper.list(null));
        return "index";
    }

    @GetMapping("/profile")
    public String profilePage() { return "profile"; }

    @PostMapping("/profile/password")
    public String changePassword(@RequestParam String oldPassword,
                                @RequestParam String newPassword,
                                HttpSession session,
                                Model model) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        if (user == null) return "redirect:/login";
        if (!user.getPassword().equals(oldPassword)) {
            model.addAttribute("error", "原密码不正确!");
            return "profile";
        }
        userMapper.updatePassword(user.getId(), newPassword);
        SysUser fresh = userMapper.findById(user.getId());
        session.setAttribute("loginUser", fresh);
        model.addAttribute("msg", "密码修改成功!");
        return "profile";
    }
}
