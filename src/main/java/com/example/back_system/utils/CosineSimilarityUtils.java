package com.example.back_system.utils;

import com.example.back_system.entity.PositionEntity;
import com.sun.istack.internal.NotNull;
import org.wltea.analyzer.core.IKSegmenter;
import org.wltea.analyzer.core.Lexeme;

import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

public class CosineSimilarityUtils {
    /**
     * 根据余弦相似度算法计算text和doc的余弦相似度
     * @param doc 长文本
     * @param text 短文本
     * @throws IOException 抛出异常
     */
    public static Double getCosine(String doc, @NotNull String text) throws IOException {
        HashMap<String, int[]> map = new HashMap<>();
        cutAndCount(doc, map, 0);
        cutAndCount(text, map, 1);
        double xy = 0;
        double x2 = 0;
        double y2 = 0;
        for (int[] value : map.values()) {
            xy += value[0] * value[1];
            x2 += value[0] * value[0];
            y2 += value[1] * value[1];
        }
        return xy/(Math.sqrt(x2) * Math.sqrt(y2));
    }

    /**
     * 分词并统计文本中的词频，结果保存在 map
     * @param text 文本
     * @param map 保存统计数据
     * @param index 操作的下标
     * @throws IOException 抛出异常
     */
    public static void cutAndCount(String text, Map<String, int[]> map, int index) throws IOException {
        StringReader sr = new StringReader(text);
        IKSegmenter ik = new IKSegmenter(sr, false);
        Lexeme lex = null;
        while ((lex = ik.next()) != null) {
            if (lex.getLexemeText().length() > 1) {
                String temp = lex.getLexemeText();
                int[] count = map.get(temp);
                if (count != null && count.length == 2) {
                    count[index]++;
                } else {
                    count = new int[2];
                    count[index] = 1;
                    map.put(temp, count);
                }
            }
        }
    }
}