package com.example.kotodoc;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.commonmark.ext.gfm.tables.TablesExtension;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
public class MemoService {

    private final MemoRepository memoRepository;
    private final Parser markdownParser;
    private final HtmlRenderer htmlRenderer;

    // コンストラクタ（初期化時にリポジトリとMarkdown変換器を準備する）
    public MemoService(MemoRepository memoRepository) {
        this.memoRepository = memoRepository;
        // GitHub形式のテーブル（表組み）に対応させる拡張設定
        this.markdownParser = Parser.builder().extensions(Collections.singletonList(TablesExtension.create())).build();
        this.htmlRenderer = HtmlRenderer.builder().extensions(Collections.singletonList(TablesExtension.create())).build();
    }

    // 全件、または検索条件に応じたメモの一覧を取得する
    public List<Memo> getAllMemos(String keyword, String tag) {
        if (keyword != null && !keyword.isEmpty()) {
            return memoRepository.findByTitleContainingOrContentContainingOrderByCreatedAtDesc(keyword, keyword);
        } else if (tag != null && !tag.isEmpty()) {
            return memoRepository.findByTagsContainingOrderByCreatedAtDesc(tag);
        } else {
            return memoRepository.findAllByOrderByCreatedAtDesc();
        }
    }

    // 特定のIDのメモを1件取得する
    public Memo getMemoById(Long id) {
        return memoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("指定されたメモが見つかりません。ID: " + id));
    }

    // メモを保存（新規作成・更新）する
    public void saveMemo(Memo memo) {
        memoRepository.save(memo);
    }

    // メモを削除する
    public void deleteMemo(Long id) {
        memoRepository.deleteById(id);
    }

    // Markdownの文字列をHTMLの文字列に変換するメソッド（詳細画面で使います）
    public String convertMarkdownToHtml(String markdownText) {
        if (markdownText == null || markdownText.isEmpty()) {
            return "";
        }
        Node document = markdownParser.parse(markdownText);
        return htmlRenderer.render(document);
    }
}