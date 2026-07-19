package com.example.kotodoc;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MemoRepository extends JpaRepository<Memo, Long> {
    
    // 【キーワード検索用】タイトルまたは本文にキーワードが含まれるメモを、作成日時の新しい順に取得する
    List<Memo> findByTitleContainingOrContentContainingOrderByCreatedAtDesc(String titleKeyword, String contentKeyword);

    // 【タグ検索用】指定したタグが含まれるメモを、作成日時の新しい順に取得する
    List<Memo> findByTagsContainingOrderByCreatedAtDesc(String tag);

    // 【デフォルト一覧用】すべてのメモを、作成日時の新しい順に取得する
    List<Memo> findAllByOrderByCreatedAtDesc();
}