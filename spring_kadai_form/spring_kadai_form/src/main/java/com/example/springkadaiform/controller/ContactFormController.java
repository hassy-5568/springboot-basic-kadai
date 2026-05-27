package com.example.springkadaiform.controller;

import org.springframework.core.Conventions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.springkadaiform.form.ContactForm;

@Controller
public class ContactFormController {

    /**
     * お問い合わせフォーム画面を表示する
     */
    @GetMapping("/form")
    public String showForm(Model model) {
        // すでにリダイレクト経由でフォームデータ（エラー含む）が存在しない場合のみ、新しく空のインスタンスを作る
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contactFormView";
    }

    /**
     * 確認画面へ進む（バリデーションチェック）
     */
    @PostMapping("/confirm")
    public String confirmForm(Model model,
                              @Validated ContactForm form,
                              BindingResult result,
                              RedirectAttributes redirectAttributes) {
        
        // もしバリデーションエラー（入力漏れなど）があった場合
        if (result.hasErrors()) {
            // 入力されたデータを次の画面（リダイレクト先）に引き継ぐ
            redirectAttributes.addFlashAttribute("contactForm", form);
            // エラー内容そのものを次の画面に引き継ぐ
            redirectAttributes.addFlashAttribute(BindingResult.MODEL_KEY_PREFIX 
                    + Conventions.getVariableName(form), result);
            
            // フォーム画面（/form）へリダイレクト（戻す）
            return "redirect:/form";
        }
        
        // エラーがなければ、確認画面用のモデルにフォームデータをセットして表示
        model.addAttribute("contactForm", form);
        return "confirmView";
    }
}