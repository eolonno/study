package be.ehb.goodsfinder.model;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(version = 1, entities = {Goods.class}, exportSchema = false)
public abstract class GoodsDb extends RoomDatabase {
    public abstract GoodsDao getGoodsEntities();
    private static GoodsDb instance;

    public static final ExecutorService databaseExecutor = Executors.newFixedThreadPool(4);

    public static GoodsDb getInstance(Context context){
        if(instance == null){
            instance = Room.databaseBuilder(context, GoodsDb.class, "goods.db").build();
        }
        return instance;
    }








}
