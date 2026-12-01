package com.example.campusconnect;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private ArrayList<Product> productList;

    public ProductAdapter(ArrayList<Product> productList) {
        this.productList = productList;
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {

        TextView txtProductName;
        TextView txtProductCategory;
        TextView txtProductPrice;
        Button btnMore;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);

            txtProductName = itemView.findViewById(R.id.txtProductName);
            txtProductCategory = itemView.findViewById(R.id.txtProductCategory);
            txtProductPrice = itemView.findViewById(R.id.txtProductPrice);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);

        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ProductViewHolder holder, int position) {

        Product product = productList.get(position);

        holder.txtProductName.setText(product.getName());
        holder.txtProductCategory.setText(product.getCategory());
        holder.txtProductPrice.setText(product.getPrice());

        // POPUP MENU
        holder.btnMore.setOnClickListener(v -> {

            PopupMenu popup = new PopupMenu(v.getContext(), v);

            popup.getMenu().add("View Details");
            popup.getMenu().add("Edit Product");
            popup.getMenu().add("Delete Product");
            popup.getMenu().add("Share Product");

            popup.setOnMenuItemClickListener(item -> {

                String option = item.getTitle().toString();

                if (option.equals("View Details")) {
                    showMessage(v, product.getName() + " - " + product.getPrice());
                }

                else if (option.equals("Edit Product")) {
                    showMessage(v, "Edit: " + product.getName());
                }

                else if (option.equals("Delete Product")) {
                    deleteProduct(holder);
                }

                else if (option.equals("Share Product")) {
                    showMessage(v, "Share: " + product.getName());
                }

                return true;
            });

            popup.show();
        });

        // CONTEXT MENU
        holder.itemView.setOnCreateContextMenuListener((menu, v, menuInfo) -> {

            menu.setHeaderTitle(product.getName());

            MenuItem details = menu.add("View Details");
            MenuItem edit = menu.add("Edit Product");
            MenuItem delete = menu.add("Delete Product");

            details.setOnMenuItemClickListener(item -> {
                showMessage(v, product.getName() + " - " + product.getPrice());
                return true;
            });

            edit.setOnMenuItemClickListener(item -> {
                showMessage(v, "Edit: " + product.getName());
                return true;
            });

            delete.setOnMenuItemClickListener(item -> {
                deleteProduct(holder);
                return true;
            });
        });

        holder.itemView.setOnLongClickListener(v -> {
            v.showContextMenu();
            return true;
        });
    }

    private void deleteProduct(ProductViewHolder holder) {

        int position = holder.getAdapterPosition();

        if (position != RecyclerView.NO_POSITION) {
            String name = productList.get(position).getName();

            productList.remove(position);
            notifyItemRemoved(position);

            Toast.makeText(
                    holder.itemView.getContext(),
                    name + " deleted",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void showMessage(View view, String message) {
        Toast.makeText(
                view.getContext(),
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}