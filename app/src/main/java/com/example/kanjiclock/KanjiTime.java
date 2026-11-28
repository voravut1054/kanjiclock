package com.example.kanjiclock;

import java.util.Locale;

/** แปลงเวลา/วันที่เป็นคันจิและฮิรางานะ (ไม่ใช้ Android API เพื่อให้ทดสอบได้) */
public final class KanjiTime {

    public static final class Result {
        public final String timeKanji;
        public final String timeKana;
        public final String dateKanji;
        public final String dateKana;
        public final String digital;

        Result(String timeKanji, String timeKana, String dateKanji, String dateKana, String digital) {
            this.timeKanji = timeKanji;
            this.timeKana = timeKana;
            this.dateKanji = dateKanji;
            this.dateKana = dateKana;
            this.digital = digital;
        }
    }

    private static final String[] DIGITS = {"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};

    // ชั่วโมงแบบ 12 ชั่วโมง (0-11) 0 = れいじ
    private static final String[] HOUR_KANA = {
            "れいじ", "いちじ", "にじ", "さんじ", "よじ", "ごじ",
            "ろくじ", "しちじ", "はちじ", "くじ", "じゅうじ", "じゅういちじ"
    };

    private static final String[] MINUTE_ONES = {
            "", "いっぷん", "にふん", "さんぷん", "よんぷん", "ごふん",
            "ろっぷん", "ななふん", "はっぷん", "きゅうふん"
    };
    private static final String[] TENS_FULL = {"", "じゅう", "にじゅう", "さんじゅう", "よんじゅう", "ごじゅう"};
    private static final String[] TENS_BEFORE_PUN = {"", "", "に", "さん", "よん", "ご"};

    private static final String[] MONTH_KANA = {
            "", "いちがつ", "にがつ", "さんがつ", "しがつ", "ごがつ", "ろくがつ",
            "しちがつ", "はちがつ", "くがつ", "じゅうがつ", "じゅういちがつ", "じゅうにがつ"
    };

    private static final String[] DAY_TENS = {"", "じゅう", "にじゅう", "さんじゅう"};
    private static final String[] DAY_ONES = {"", "いち", "に", "さん", "よん", "ご", "ろく", "しち", "はち", "く"};

    // Calendar.DAY_OF_WEEK: 1 = อาทิตย์ ... 7 = เสาร์
    private static final String[] WEEK_KANJI = {"", "日", "月", "火", "水", "木", "金", "土"};
    private static final String[] WEEK_KANA = {"", "にち", "げつ", "か", "すい", "もく", "きん", "ど"};

    private KanjiTime() {}

    /** เลขคันจิ 0-99 */
    static String kanjiNumber(int n) {
        if (n < 10) return DIGITS[n];
        if (n < 20) return "十" + (n % 10 == 0 ? "" : DIGITS[n % 10]);
        return DIGITS[n / 10] + "十" + (n % 10 == 0 ? "" : DIGITS[n % 10]);
    }

    static String minuteKana(int m) {
        if (m == 0) return "";
        int tens = m / 10;
        int ones = m % 10;
        if (ones == 0) {
            return tens == 1 ? "じゅっぷん" : TENS_BEFORE_PUN[tens] + "じゅっぷん";
        }
        return TENS_FULL[tens] + MINUTE_ONES[ones];
    }

    static String dayKana(int d) {
        switch (d) {
            case 1: return "ついたち";
            case 2: return "ふつか";
            case 3: return "みっか";
            case 4: return "よっか";
            case 5: return "いつか";
            case 6: return "むいか";
            case 7: return "なのか";
            case 8: return "ようか";
            case 9: return "ここのか";
            case 10: return "とおか";
            case 14: return "じゅうよっか";
            case 20: return "はつか";
            case 24: return "にじゅうよっか";
            default:
                return DAY_TENS[d / 10] + DAY_ONES[d % 10] + "にち";
        }
    }

    /**
     * @param hour24    0-23
     * @param minute    0-59
     * @param month     1-12
     * @param day       1-31
     * @param dayOfWeek ค่าแบบ Calendar.DAY_OF_WEEK (1 = อาทิตย์ ... 7 = เสาร์)
     */
    public static Result of(int hour24, int minute, int month, int day, int dayOfWeek) {
        boolean am = hour24 < 12;
        int h12 = hour24 % 12;

        String ampmKanji = am ? "午前" : "午後";
        String ampmKana = am ? "ごぜん" : "ごご";

        String timeKanji = ampmKanji + kanjiNumber(h12) + "時"
                + (minute == 0 ? "" : kanjiNumber(minute) + "分");
        String timeKana = ampmKana + " " + HOUR_KANA[h12]
                + (minute == 0 ? "" : " " + minuteKana(minute));

        String dateKanji = kanjiNumber(month) + "月" + kanjiNumber(day) + "日 "
                + WEEK_KANJI[dayOfWeek] + "曜日";
        String dateKana = MONTH_KANA[month] + " " + dayKana(day) + " " + WEEK_KANA[dayOfWeek] + "ようび";

        String digital = String.format(Locale.US, "%02d:%02d", hour24, minute);
        return new Result(timeKanji, timeKana, dateKanji, dateKana, digital);
    }
}
