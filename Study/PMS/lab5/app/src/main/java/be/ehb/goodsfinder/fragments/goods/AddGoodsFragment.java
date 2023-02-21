package be.ehb.goodsfinder.fragments.goods;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.squareup.picasso.Picasso;

import be.ehb.goodsfinder.R;
import be.ehb.goodsfinder.model.Goods;
import be.ehb.goodsfinder.model.GoodsVm;

import static android.app.Activity.RESULT_OK;

public class AddGoodsFragment extends Fragment {

    private EditText etRecipeName, etRecipeIngredients, etRecipeDescription;
    private Goods selected;
    private FragmentActivity fragmentActivity;
    private static final int PICK_IMAGE_REQUEST = 0;
    private Uri imageUri;
    private ImageView loadImageView;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        fragmentActivity = (FragmentActivity) context;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        setHasOptionsMenu(true);
        super.onCreate(savedInstanceState);
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view =  inflater.inflate(R.layout.fragment_add_goods, container, false);
        selected = (getArguments() != null)?(Goods) getArguments().getSerializable("InsertedGoods"):null;
        etRecipeName = view.findViewById(R.id.et_recipe_name);
        etRecipeIngredients = view.findViewById(R.id.et_recipe_ingredients);
        etRecipeDescription = view.findViewById(R.id.et_recipe_description);
        loadImageView = view.findViewById(R.id.imageLoadView);

        Button btnLoadImage = view.findViewById(R.id.btn_load_image);
        Button btnSaveGoods = view.findViewById(R.id.btn_recipe_save);

        if(selected != null) {
            etRecipeName.setText(selected.getTitle());
            etRecipeIngredients.setText(selected.getPlaceOfDiscovery());
            etRecipeDescription.setText(selected.getDescription());
            Picasso.get()
                    .load(selected.getImage())
                    .fit()
                    .centerCrop()
                    .placeholder(R.drawable.ic_image_placeholder)
                    .error(R.drawable.ic_image_error)
                    .into(loadImageView);
        }


        btnLoadImage.setOnClickListener(v -> openImageChooser());

        btnSaveGoods.setOnClickListener(v -> {
            GoodsVm viewModel = new ViewModelProvider(fragmentActivity).get(GoodsVm.class);
            try{
            if(etRecipeName.getText().toString().matches("") || etRecipeIngredients.getText().toString().matches("") || etRecipeDescription.getText().toString().matches("") || loadImageView.getDrawable() == null) {
                Toast.makeText(getContext(), "Please fill in all fields !", Toast.LENGTH_SHORT).show();
            }else {
                if (selected == null) {
                    Goods recipe = new Goods(etRecipeName.getText().toString(), etRecipeIngredients.getText().toString(), etRecipeDescription.getText().toString(), imageUri.toString());
                    viewModel.insertGoods(recipe);
                    Toast.makeText(getContext(), "Goods added successfully !", Toast.LENGTH_SHORT).show();
                } else {
                    selected.setTitle(etRecipeName.getText().toString());
                    selected.setPlaceOfDiscovery(etRecipeIngredients.getText().toString());
                    selected.setDescription(etRecipeDescription.getText().toString());
                    selected.setImage(imageUri.toString());
                    viewModel.updateGoods(selected);
                }
                Navigation.findNavController(v).navigate(R.id.action_addRecipeFragment_to_recipesFragment);
            }
            }catch (Exception e){
                Toast.makeText(getContext(),"ERROR: " + e, Toast.LENGTH_SHORT).show();
            }
        });
        return view;
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
            if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
                imageUri = data.getData();
                Picasso.get().load(imageUri).into(loadImageView);
            }
    }

    public void openImageChooser(){
        Intent i = new Intent();
        i.setType("image/*");
        i.setAction(Intent.ACTION_OPEN_DOCUMENT);
        startActivityForResult(Intent.createChooser(i,"Choose an image"),0);
    }

}