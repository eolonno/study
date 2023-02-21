package be.ehb.goodsfinder.model;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface GoodsDao {

    @Insert
    void insertGoods(Goods goods);

    @Update
    void updateGoods(Goods goods);

    @Delete
    void deleteGoods(Goods goods);

    @Query("SELECT * FROM Goods ORDER BY title")
    LiveData<List<Goods>> getAllGoods();

    @Query("SELECT * FROM Goods WHERE title LIKE :title")
    LiveData<List<Goods>> findGoodsByTitle(String title);


}
