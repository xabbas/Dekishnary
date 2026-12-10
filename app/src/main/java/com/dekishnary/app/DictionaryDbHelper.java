package com.dekishnary.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/** Offline English–Urdu dictionary. Search is intentionally local and instant. */
public class DictionaryDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "lafz_dictionary.db";
    private static final int DB_VERSION = 2;
    public DictionaryDbHelper(Context context) { super(context, DB_NAME, null, DB_VERSION); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE words (id INTEGER PRIMARY KEY AUTOINCREMENT, word TEXT NOT NULL UNIQUE, pronunciation TEXT, meaning TEXT NOT NULL, urdu TEXT, example TEXT, part_of_speech TEXT, is_favorite INTEGER NOT NULL DEFAULT 0, last_viewed INTEGER NOT NULL DEFAULT 0)");
        String[][] words = {
            {"abundant","uh-BUN-dənt","more than enough","وافر","The garden has abundant sunlight.","adjective"},{"brave","brāv","ready to face difficulty","بہادر","She was brave enough to try again.","adjective"},{"calm","kɑːm","peaceful and relaxed","پُرسکون","Take a calm breath before you begin.","adjective"},{"curious","KYUR-ee-us","eager to learn or know","جستجو کرنے والا","A curious mind asks good questions.","adjective"},{"delight","di-LĪT","great pleasure or joy","خوشی","The surprise was a delight.","noun"},{"eager","EE-gər","very keen or excited","مشتاق","He is eager to learn Urdu.","adjective"},{"gentle","JEN-təl","kind and soft in manner","نرم مزاج","Use a gentle voice with the child.","adjective"},{"honest","ON-ist","truthful and sincere","ایماندار","An honest answer builds trust.","adjective"},{"imagine","i-MAJ-in","to form a picture in your mind","تصور کرنا","Imagine a city full of gardens.","verb"},{"journey","JUR-nee","a trip from one place to another","سفر","Every journey starts with one step.","noun"},{"kindness","KIND-nis","the quality of being caring","مہربانی","Small acts of kindness matter.","noun"},{"learn","lurn","to gain knowledge or skill","سیکھنا","We learn something new every day.","verb"},{"meaning","MEE-ning","what a word or thing expresses","مطلب","What is the meaning of this phrase?","noun"},{"notice","NOH-tis","to become aware of something","غور کرنا","Did you notice the new sign?","verb"},{"patient","PAY-shənt","able to wait calmly","صابر","Be patient while the app loads.","adjective"},{"quiet","KWY-it","making little or no sound","خاموش","The library is quiet in the morning.","adjective"},{"respect","ri-SPEKT","admiration for someone or something","احترام","Listen with respect.","noun"},{"simple","SIM-pəl","easy to understand or do","سادہ","Keep the explanation simple.","adjective"},{"thrive","thryv","to grow strongly and well","ترقی کرنا","Plants thrive with light and water.","verb"},{"unique","yoo-NEEK","one of a kind","منفرد","Every language has a unique rhythm.","adjective"},{"value","VAL-yoo","importance or worth","قدر","Time is a value we should protect.","noun"},{"wander","WON-dər","to walk without a fixed plan","آوارہ پھرنا","We like to wander through old streets.","verb"},{"wisdom","WIZ-dəm","good judgement from experience","دانائی","Wisdom grows when we listen.","noun"},{"wonder","WUN-dər","a feeling of surprise and admiration","حیرت","The night sky fills me with wonder.","noun"}
        };
        for (String[] word : words) { ContentValues v=new ContentValues(); v.put("word",word[0]); v.put("pronunciation",word[1]); v.put("meaning",word[2]); v.put("urdu",word[3]); v.put("example",word[4]); v.put("part_of_speech",word[5]); db.insert("words",null,v); }
    }
    public List<MainActivity.Entry> find(String query,int mode){ List<MainActivity.Entry> result=new ArrayList<>(); String term=query==null?"":query.trim(); String like="%"+term+"%"; String where=""; List<String> args=new ArrayList<>(); if(!term.isEmpty()){where="(word LIKE ? OR meaning LIKE ? OR urdu LIKE ?)";args.add(like);args.add(like);args.add(like);} if(mode==1)where=where.isEmpty()?"is_favorite=1":where+" AND is_favorite=1"; if(mode==2)where=where.isEmpty()?"last_viewed>0":where+" AND last_viewed>0"; String order=term.isEmpty()?(mode==2?"last_viewed DESC":"word COLLATE NOCASE ASC"):"CASE WHEN word LIKE ? THEN 0 WHEN urdu LIKE ? THEN 1 ELSE 2 END, word COLLATE NOCASE ASC"; if(!term.isEmpty()){args.add(0,like);args.add(1,like);} Cursor c=getReadableDatabase().query("words",null,where.isEmpty()?null:where,args.toArray(new String[0]),null,null,order,mode==2?"30":null); try{while(c.moveToNext())result.add(MainActivity.Entry.from(c));}finally{c.close();} return result; }
    public MainActivity.Entry daily(){ return find("",0).get(7); }
    public void viewed(long id){ContentValues v=new ContentValues();v.put("last_viewed",System.currentTimeMillis());getWritableDatabase().update("words",v,"id=?",new String[]{String.valueOf(id)});}
    public void favorite(long id,boolean value){ContentValues v=new ContentValues();v.put("is_favorite",value?1:0);getWritableDatabase().update("words",v,"id=?",new String[]{String.valueOf(id)});}
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){db.execSQL("DROP TABLE IF EXISTS words");onCreate(db);}
}
