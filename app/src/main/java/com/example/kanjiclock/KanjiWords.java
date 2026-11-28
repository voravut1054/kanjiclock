package com.example.kanjiclock;

/** คันจิ N5 ที่สลับทุก 15 นาที + ชื่อวัน/เดือนภาษาอังกฤษ (ไม่ใช้ Android API) */
public final class KanjiWords {

    public static final int MINUTES_PER_WORD = 15;

    public static final class Word {
        public final String kanji, kana, romaji, meaning;
        Word(String[] a) { kanji = a[0]; kana = a[1]; romaji = a[2]; meaning = a[3]; }
    }

    // {คันจิ, ฮิรางานะ, โรมาจิ, ความหมายอังกฤษ}
    private static final String[][] RAW = {
        {"一", "ひとつ", "hitotsu", "one"},
        {"二", "ふたつ", "futatsu", "two"},
        {"三", "みっつ", "mittsu", "three"},
        {"四", "よっつ", "yottsu", "four"},
        {"五", "いつつ", "itsutsu", "five"},
        {"六", "むっつ", "muttsu", "six"},
        {"七", "ななつ", "nanatsu", "seven"},
        {"八", "やっつ", "yattsu", "eight"},
        {"九", "ここのつ", "kokonotsu", "nine"},
        {"十", "とお", "too", "ten"},
        {"百", "ひゃく", "hyaku", "hundred"},
        {"千", "せん", "sen", "thousand"},
        {"万", "まん", "man", "ten thousand"},
        {"円", "えん", "en", "yen"},
        {"年", "とし", "toshi", "year"},
        {"日", "ひ", "hi", "day / sun"},
        {"月", "つき", "tsuki", "month / moon"},
        {"火", "ひ", "hi", "fire"},
        {"水", "みず", "mizu", "water"},
        {"木", "き", "ki", "tree / wood"},
        {"金", "かね", "kane", "gold / money"},
        {"土", "つち", "tsuchi", "earth / soil"},
        {"曜", "よう", "you", "day of the week"},
        {"時", "とき", "toki", "time / hour"},
        {"分", "ふん", "fun", "minute"},
        {"半", "はん", "han", "half"},
        {"午", "ご", "go", "noon"},
        {"前", "まえ", "mae", "before / front"},
        {"後", "あと", "ato", "after / behind"},
        {"間", "あいだ", "aida", "between / interval"},
        {"今", "いま", "ima", "now"},
        {"何", "なに", "nani", "what"},
        {"毎", "まい", "mai", "every"},
        {"先", "さき", "saki", "previous / ahead"},
        {"週", "しゅう", "shuu", "week"},
        {"人", "ひと", "hito", "person"},
        {"男", "おとこ", "otoko", "man"},
        {"女", "おんな", "onna", "woman"},
        {"子", "こ", "ko", "child"},
        {"友", "とも", "tomo", "friend"},
        {"父", "ちち", "chichi", "father"},
        {"母", "はは", "haha", "mother"},
        {"学", "まなぶ", "manabu", "study"},
        {"校", "こう", "kou", "school"},
        {"生", "いきる", "ikiru", "life / birth"},
        {"名", "な", "na", "name"},
        {"語", "ご", "go", "language"},
        {"本", "ほん", "hon", "book"},
        {"話", "はなす", "hanasu", "talk / story"},
        {"読", "よむ", "yomu", "read"},
        {"書", "かく", "kaku", "write"},
        {"聞", "きく", "kiku", "hear / ask"},
        {"見", "みる", "miru", "see"},
        {"食", "たべる", "taberu", "eat"},
        {"飲", "のむ", "nomu", "drink"},
        {"行", "いく", "iku", "go"},
        {"来", "くる", "kuru", "come"},
        {"出", "でる", "deru", "go out / take out"},
        {"入", "いる", "iru", "enter"},
        {"立", "たつ", "tatsu", "stand"},
        {"休", "やすむ", "yasumu", "rest"},
        {"上", "うえ", "ue", "up / above"},
        {"下", "した", "shita", "down / below"},
        {"中", "なか", "naka", "middle / inside"},
        {"大", "おおきい", "ookii", "big"},
        {"小", "ちいさい", "chiisai", "small"},
        {"高", "たかい", "takai", "tall / expensive"},
        {"安", "やすい", "yasui", "cheap / safe"},
        {"新", "あたらしい", "atarashii", "new"},
        {"古", "ふるい", "furui", "old (things)"},
        {"長", "ながい", "nagai", "long"},
        {"多", "おおい", "ooi", "many"},
        {"少", "すくない", "sukunai", "few / a little"},
        {"白", "しろい", "shiroi", "white"},
        {"右", "みぎ", "migi", "right"},
        {"左", "ひだり", "hidari", "left"},
        {"外", "そと", "soto", "outside"},
        {"国", "くに", "kuni", "country"},
        {"山", "やま", "yama", "mountain"},
        {"川", "かわ", "kawa", "river"},
        {"田", "た", "ta", "rice field"},
        {"天", "てん", "ten", "sky / heaven"},
        {"気", "き", "ki", "spirit / air"},
        {"雨", "あめ", "ame", "rain"},
        {"電", "でん", "den", "electricity"},
        {"車", "くるま", "kuruma", "car"},
        {"門", "かど", "kado", "gate"},
        {"駅", "えき", "eki", "station"},
        {"店", "みせ", "mise", "shop"},
        {"北", "きた", "kita", "north"},
        {"南", "みなみ", "minami", "south"},
        {"東", "ひがし", "higashi", "east"},
        {"西", "にし", "nishi", "west"},
        {"口", "くち", "kuchi", "mouth"},
        {"目", "め", "me", "eye"},
        {"耳", "みみ", "mimi", "ear"},
        {"手", "て", "te", "hand"},
        {"足", "あし", "ashi", "foot / leg"},
        {"力", "ちから", "chikara", "power"},
        {"花", "はな", "hana", "flower"}
    };

    public static final int COUNT = RAW.length;

    /** localMinutes = นาทีนับจาก epoch ตามเวลาท้องถิ่น */
    public static Word forMinute(long localMinutes) {
        long slot = Math.floorDiv(localMinutes, (long) MINUTES_PER_WORD);
        int i = (int) Math.floorMod(slot, (long) COUNT);
        return new Word(RAW[i]);
    }

    private static final String[] WEEK_EN = {"", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
    private static final String[] WEEK_KANJI = {"", "日", "月", "火", "水", "木", "金", "土"};
    private static final String[] MONTH_EN = {"", "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    /** เช่น "Sat, Nov 28" (dayOfWeek ตาม Calendar: 1=อาทิตย์) */
    public static String dateEnglish(int month, int day, int dayOfWeek) {
        return WEEK_EN[dayOfWeek].substring(0, 3) + ", " + MONTH_EN[month] + " " + day;
    }

    /** เช่น "土曜日・Saturday" */
    public static String weekday(int dayOfWeek) {
        return WEEK_KANJI[dayOfWeek] + "曜日・" + WEEK_EN[dayOfWeek];
    }
}
