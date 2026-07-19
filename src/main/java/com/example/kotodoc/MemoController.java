package com.example.kotodoc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/")
public class MemoController {

    private final MemoService memoService;

    // サービスをコントローラーに注入（コンストラクタ注入）
    public MemoController(MemoService memoService) {
        this.memoService = memoService;
    }

    // 1. メモ一覧・検索画面
    @GetMapping
    public String listMemos(@RequestParam(value = "keyword", required = false) String keyword,
                            @RequestParam(value = "tag", required = false) String tag,
                            Model model) {
        List<Memo> memos = memoService.getAllMemos(keyword, tag);
        model.addAttribute("memos", memos);
        model.addAttribute("keyword", keyword);
        model.addAttribute("tag", tag);
        return "memos/list"; // templates/memos/list.html を呼び出す
    }

    // 2. メモ詳細画面
    @GetMapping("/memos/{id}")
    public String detailMemo(@PathVariable("id") Long id, Model model) {
        Memo memo = memoService.getMemoById(id);
        // MarkdownをHTMLに変換してモデルに詰める
        String htmlContent = memoService.convertMarkdownToHtml(memo.getContent());
        
        model.addAttribute("memo", memo);
        model.addAttribute("htmlContent", htmlContent);
        return "memos/detail"; // templates/memos/detail.html を呼び出す
    }

    // 3. メモ新規作成画面
    @GetMapping("/memos/new")
    public String newMemoForm(Model model) {
        model.addAttribute("memo", new Memo());
        return "memos/form"; // templates/memos/form.html を呼び出す
    }

    // 4. メモ編集画面
    @GetMapping("/memos/{id}/edit")
    public String editMemoForm(@PathVariable("id") Long id, Model model) {
        Memo memo = memoService.getMemoById(id);
        model.addAttribute("memo", memo);
        return "memos/form"; // 新規作成と同じform.htmlを再利用する
    }

    // 5. 新規保存処理
    @PostMapping("/memos")
    public String createMemo(@ModelAttribute Memo memo) {
        memoService.saveMemo(memo);
        return "redirect:/"; // 保存したら一覧画面へリダイレクト
    }

    // 6. 更新処理
    @PostMapping("/memos/{id}/update")
    public String updateMemo(@PathVariable("id") Long id, @ModelAttribute Memo memo) {
        memo.setId(id); // URLのIDをセットして上書き保存にする
        memoService.saveMemo(memo);
        return "redirect:/memos/" + id; // 更新したら詳細画面へリダイレクト
    }

    // 7. 削除処理
    @PostMapping("/memos/{id}/delete")
    public String deleteMemo(@PathVariable("id") Long id) {
        memoService.deleteMemo(id);
        return "redirect:/"; // 削除したら一覧画面へリダイレクト
    }
}