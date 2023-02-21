package be.ehb.goodsfinder.model;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class GoodsVm extends AndroidViewModel {

    private final GoodsDb goodsDb;
    private LiveData<List<Goods>> goodsList;

    public GoodsVm(@NonNull Application application) {
        super(application);
        goodsDb = GoodsDb.getInstance(application);
    }

    public LiveData<List<Goods>> getGoodsList() {
        return goodsDb.getGoodsEntities().getAllGoods();
    }


    public void insertGoods(Goods goods){
        GoodsDb.databaseExecutor.execute(()->{
            goodsDb.getGoodsEntities().insertGoods(goods);
        });
    }

    public void updateGoods(Goods goods){
        GoodsDb.databaseExecutor.execute(()->{
            goodsDb.getGoodsEntities().updateGoods(goods);
        });
    }

    public void deleteGoods(Goods goods){
        GoodsDb.databaseExecutor.execute(()->{
            goodsDb.getGoodsEntities().deleteGoods(goods);
        });
    }




}
