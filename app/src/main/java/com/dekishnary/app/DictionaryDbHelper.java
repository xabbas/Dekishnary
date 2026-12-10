package com.dekishnary.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/** Small offline dictionary store. The seed data can later be replaced by an import/sync pipeline. */
public class DictionaryDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "lafz.db";
    private static final int DB_VERSION = 1;
    public DictionaryDbHelper(Context context) { super(context, DB_NAME, null, DB_VERSION); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE words (id INTEGER PRIMARY KEY AUTOINCREMENT, word TEXT NOT NULL UNIQUE, pronunciation TEXT, meaning TEXT NOT NULL, urdu TEXT, example TEXT, part_of_speech TEXT, is_favorite INTEGER NOT NULL DEFAULT 0, last_viewed INTEGER NOT NULL DEFAULT 0)");
        String[][] seed = new String[][] {
            {"abundant","uh-BUN-dunt","more than enough","وافر","The garden has abundant sunlight.","adjective"},{"brave","brayv","ready to face difficulty","بہادر","She was brave enough to try again.","adjective"},{"calm","kaam","peaceful and relaxed","پُرسکون","Take a calm breath before you begin.","adjective"},{"curious","KYUR-ee-us","eager to learn or know","جستجو کرنے والا","A curious mind asks good questions.","adjective"},{"delight","di-LITE","great pleasure or joy","خوشی","The surprise was a delight.","noun"},{"eager","EE-ger","very keen or excited","مشتاق","He is eager to learn Urdu.","adjective"},{"gentle","JEN-tul","kind and soft in manner","نرم مزاج","Use a gentle voice with the child.","adjective"},{"honest","ON-ist","truthful and sincere","ایماندار","An honest answer builds trust.","adjective"},{"imagine","i-MAJ-in","to form a picture in your mind","تصور کرنا","Imagine a city full of gardens.","verb"},{"journey","JUR-nee","a trip from one place to another","سفر","Every journey starts with one step.","noun"},{"kindness","KIND-nis","the quality of being caring","مہربانی","Small acts of kindness matter.","noun"},{"learn","lurn","to gain knowledge or skill","سیکھنا","We learn something new every day.","verb"},{"meaning","MEE-ning","what a word or thing expresses","مطلب","What is the meaning of this phrase?","noun"},{"notice","NOH-tis","to become aware of something","غور کرنا","Did you notice the new sign?","verb"},{"patient","PAY-shunt","able to wait calmly","صابر","Be patient while the app loads.","adjective"},{"quiet","KWY-it","making little or no sound","خاموش","The library is quiet in the morning.","adjective"},{"respect","ri-SPEKT","admiration for someone or something","احترام","Listen with respect.","noun"},{"simple","SIM-pul","easy to understand or do","سادہ","Keep the explanation simple.","adjective"},{"thrive","thryv","to grow strongly and well","ترقی کرنا","Plants thrive with light and water.","verb"},{"unique","yoo-NEEK","one of a kind","منفرد","Every language has a unique rhythm.","adjective"},{"value","VAL-yoo","importance or worth","قدر","Time is a value we should protect.","noun"},{"wander","WON-der","to walk without a fixed plan","آوارہ پھرنا","We like to wander through old streets.","verb"},{"wisdom","WIZ-dum","good judgement from experience","دانائی","Wisdom grows when we listen.","noun"},{"wonder","WUN-der","a feeling of surprise and admiration","حیرت","The night sky fills me with wonder.","noun"}
        };
        for (String[] row : seed) insert(db, row);
    }
    private void insert(SQLiteDatabase db, String[] row) { ContentValues v=new ContentValues();v.put("word",row[0]);v.put("pronunciation",row[1]);v.put("meaning",row[2]);v.put("urdu",row[3]);v.put("example",row[4]);v.put("part_of_speech",row[5]);db.insert("words",null,v); }
    public List<MainActivity.Entry> find(String query,int mode){List<MainActivity.Entry> result=new ArrayList<>();SQLiteDatabase db=getReadableDatabase();String q="%"+(query==null?"":query.trim())+"%";String where="";List<String> args=new ArrayList<>();if(query!=null&&!query.trim().isEmpty()){where="(word LIKE ? OR meaning LIKE ? OR urdu LIKE ?)";args.add(q);args.add(q);args.add(q);}if(mode==1)where=where.isEmpty()?"is_favorite=1":where+" AND is_favorite=1";if(mode==2)where=where.isEmpty()?"last_viewed>0":where+" AND last_viewed>0";String order=mode==2?"last_viewed DESC":"word COLLATE NOCASE ASC";Cursor c=db.query("words",null,where.isEmpty()?null:where,args.toArray(new String[0]),null,null,order,mode==2?"30":null);try{while(c.moveToNext())result.add(MainActivity.Entry.from(c));}finally{c.close();}return result;}
    public void viewed(long id){ContentValues v=new ContentValues();v.put("last_viewed",System.currentTimeMillis());getWritableDatabase().update("words",v,"id=?",new String[]{String.valueOf(id)});}
    public void favorite(long id,boolean value){ContentValues v=new ContentValues();v.put("is_favorite",value?1:0);getWritableDatabase().update("words",v,"id=?",new String[]{String.valueOf(id)});}
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion) { }
}
