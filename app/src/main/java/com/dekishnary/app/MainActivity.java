package com.dekishnary.app;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MainActivity extends android.app.Activity {
    private final List<Entry> entries = Arrays.asList(
        new Entry("abundant", "uh-BUN-dunt", "more than enough", "وافر", "The garden has abundant sunlight."),
        new Entry("brave", "brayv", "ready to face difficulty", "بہادر", "She was brave enough to try again."),
        new Entry("calm", "kaam", "peaceful and relaxed", "پُرسکون", "Take a calm breath before you begin."),
        new Entry("curious", "KYUR-ee-us", "eager to learn or know", "جستجو کرنے والا", "A curious mind asks good questions."),
        new Entry("delight", "di-LITE", "great pleasure or joy", "خوشی", "The surprise was a delight."),
        new Entry("eager", "EE-ger", "very keen or excited", "مشتاق", "He is eager to learn Urdu."),
        new Entry("gentle", "JEN-tul", "kind and soft in manner", "نرم مزاج", "Use a gentle voice with the child."),
        new Entry("honest", "ON-ist", "truthful and sincere", "ایماندار", "An honest answer builds trust."),
        new Entry("imagine", "i-MAJ-in", "to form a picture in your mind", "تصور کرنا", "Imagine a city full of gardens."),
        new Entry("journey", "JUR-nee", "a trip from one place to another", "سفر", "Every journey starts with one step."),
        new Entry("kindness", "KIND-nis", "the quality of being caring", "مہربانی", "Small acts of kindness matter."),
        new Entry("learn", "lurn", "to gain knowledge or skill", "سیکھنا", "We learn something new every day."),
        new Entry("meaning", "MEE-ning", "what a word or thing expresses", "مطلب", "What is the meaning of this phrase?"),
        new Entry("notice", "NOH-tis", "to become aware of something", "غور کرنا", "Did you notice the new sign?"),
        new Entry("patient", "PAY-shunt", "able to wait calmly", "صابر", "Be patient while the app loads."),
        new Entry("quiet", "KWY-it", "making little or no sound", "خاموش", "The library is quiet in the morning."),
        new Entry("respect", "ri-SPEKT", "admiration for someone or something", "احترام", "Listen with respect."),
        new Entry("simple", "SIM-pul", "easy to understand or do", "سادہ", "Keep the explanation simple."),
        new Entry("thrive", "thryv", "to grow strongly and well", "ترقی کرنا", "Plants thrive with light and water."),
        new Entry("unique", "yoo-NEEK", "one of a kind", "منفرد", "Every language has a unique rhythm."),
        new Entry("value", "VAL-yoo", "importance or worth", "قدر", "Time is a value we should protect."),
        new Entry("wander", "WON-der", "to walk without a fixed plan", "آوارہ پھرنا", "We like to wander through old streets."),
        new Entry("wisdom", "WIZ-dum", "good judgement from experience", "دانائی", "Wisdom grows when we listen."),
        new Entry("wonder", "WUN-der", "a feeling of surprise and admiration", "حیرت", "The night sky fills me with wonder.")
    );
    private LinearLayout list;
    private TextView count;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(247,247,252));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(buildScreen());
    }

    private View buildScreen() {
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(Color.rgb(247,247,252));
        LinearLayout header = new LinearLayout(this); header.setOrientation(LinearLayout.VERTICAL); header.setPadding(dp(22), dp(22), dp(22), dp(8));
        TextView brand = text("Lafz", 34, Color.rgb(35,35,55), true); header.addView(brand);
        TextView sub = text("English ↔ اردو  ·  Your everyday word companion", 14, Color.rgb(100,101,125), false); header.addView(sub, lp(-1, -2, 0, 0, 0, 14));
        EditText search = new EditText(this); search.setSingleLine(); search.setHint("Search a word or meaning"); search.setTextSize(16); search.setTextColor(Color.rgb(38,38,55)); search.setHintTextColor(Color.rgb(145,145,165)); search.setPadding(dp(16), 0, dp(14), 0); search.setBackground(round(Color.WHITE, 18));
        header.addView(search, lp(-1, dp(54), 0, 18, 0, 0));
        HorizontalScrollView scroll = new HorizontalScrollView(this); scroll.setHorizontalScrollBarEnabled(false); LinearLayout chips = new LinearLayout(this); chips.setPadding(0, 0, 0, dp(4));
        chips.addView(chip("All words", true)); chips.addView(chip("English → اردو", false)); chips.addView(chip("English → English", false)); scroll.addView(chips); header.addView(scroll, lp(-1, dp(44), 0, 0, 0, 4));
        LinearLayout titleRow = new LinearLayout(this); titleRow.setGravity(Gravity.CENTER_VERTICAL); TextView title = text("Today’s words", 20, Color.rgb(35,35,55), true); titleRow.addView(title, new LinearLayout.LayoutParams(0, -2, 1)); count = text("24 entries", 13, Color.rgb(100,101,125), false); titleRow.addView(count); header.addView(titleRow, lp(-1, dp(36), 0, 6, 0, 0)); root.addView(header);
        ScrollView sv = new ScrollView(this); list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); list.setPadding(dp(22), 0, dp(22), dp(30)); sv.addView(list); root.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1)); render(entries);
        search.addTextChangedListener(new TextWatcher(){ public void beforeTextChanged(CharSequence s,int a,int b,int c){} public void onTextChanged(CharSequence s,int a,int b,int c){ filter(s.toString()); } public void afterTextChanged(Editable e){} }); return root;
    }

    private TextView chip(String label, boolean selected) { TextView v = text(label, 13, selected ? Color.WHITE : Color.rgb(85,85,110), true); v.setGravity(Gravity.CENTER); v.setPadding(dp(16),0,dp(16),0); v.setBackground(round(selected ? Color.rgb(91,92,226) : Color.WHITE, 20)); v.setTag(label); v.setOnClickListener(x -> { for(int i=0;i<((ViewGroup)v.getParent()).getChildCount();i++){ TextView c=(TextView)((ViewGroup)v.getParent()).getChildAt(i); c.setTextColor(c==v?Color.WHITE:Color.rgb(85,85,110)); c.setBackground(round(c==v?Color.rgb(91,92,226):Color.WHITE,20)); }}); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-2,dp(38)); p.setMargins(0,0,dp(8),0); v.setLayoutParams(p); return v; }
    private void filter(String raw) { String q=raw.toLowerCase(Locale.ROOT).trim(); List<Entry> found=new ArrayList<>(); for(Entry e:entries) if(q.isEmpty()||e.word.contains(q)||e.meaning.contains(q)||e.urdu.contains(q)) found.add(e); render(found); }
    private void render(List<Entry> data) { list.removeAllViews(); count.setText(data.size()+" entr"+(data.size()==1?"y":"ies")); for(Entry e:data) list.addView(card(e)); }
    private View card(Entry e) { LinearLayout card=new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(dp(18),dp(15),dp(18),dp(15)); card.setBackground(round(Color.WHITE,18)); TextView top=text(e.word,21,Color.rgb(35,35,55),true); card.addView(top); TextView pron=text("/"+e.pronunciation+"/",12,Color.rgb(124,124,150),false); card.addView(pron,lp(-1,-2,0,2,0,7)); LinearLayout meaning=new LinearLayout(this); meaning.setGravity(Gravity.CENTER_VERTICAL); TextView def=text(e.meaning,15,Color.rgb(65,65,85),false); meaning.addView(def,new LinearLayout.LayoutParams(0,-2,1)); TextView urdu=text(e.urdu,18,Color.rgb(91,92,226),true); meaning.addView(urdu); card.addView(meaning); TextView ex=text("“ "+e.example+" ”",13,Color.rgb(110,110,130),false); ex.setTypeface(Typeface.create("sans",Typeface.ITALIC)); card.addView(ex,lp(-1,-2,0,9,0,0)); LinearLayout.LayoutParams p=lp(-1,-2,0,0,0,10); card.setLayoutParams(p); return card; }
    private TextView text(String s,int size,int color,boolean bold){ TextView v=new TextView(this); v.setText(s); v.setTextSize(size); v.setTextColor(color); if(bold)v.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return v; }
    private GradientDrawable round(int color,int radius){ GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d; }
    private LinearLayout.LayoutParams lp(int w,int h,int l,int t,int r,int b){ LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h); p.setMargins(dp(l),dp(t),dp(r),dp(b)); return p; }
    private int dp(int value){ return (int)(value*getResources().getDisplayMetrics().density+0.5f); }
    private static class Entry { String word,pronunciation,meaning,urdu,example; Entry(String w,String p,String m,String u,String e){word=w;pronunciation=p;meaning=m;urdu=u;example=e;} }
}
