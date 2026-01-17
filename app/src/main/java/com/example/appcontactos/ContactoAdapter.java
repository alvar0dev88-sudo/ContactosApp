package com.example.appcontactos;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import coil.Coil;
import coil.ImageLoader;
import coil.request.ImageRequest;
import java.util.List;

public class ContactoAdapter extends RecyclerView.Adapter<ContactoAdapter.ViewHolder> {

    private List<Contacto> listaContactos;
    private Context context;
    private ContactosDB db;

    public ContactoAdapter(Context context, List<Contacto> listaContactos) {
        this.context = context;
        this.listaContactos = listaContactos;
        this.db = new ContactosDB(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contacto, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Contacto contacto = listaContactos.get(position);
        holder.tvNombre.setText(contacto.getNombre());
        holder.tvTelefono.setText(contacto.getTelefono());

        ImageLoader imageLoader = Coil.imageLoader(context);
        ImageRequest request = new ImageRequest.Builder(context)
                .data(contacto.getImagenId())
                .target(holder.imgFoto)
                .placeholder(R.drawable.ic_contact_default)
                .error(R.drawable.ic_contact_default)
                .build();
        imageLoader.enqueue(request);

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                mostrarPopup(v, contacto, holder.getAdapterPosition());
                return true;
            }
        });
    }

    private void mostrarPopup(View v, Contacto c, int position) {
        PopupMenu popup = new PopupMenu(context, v);
        popup.getMenu().add("Editar");
        popup.getMenu().add("Eliminar");

        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if (item.getTitle().equals("Eliminar")) {
                    db.eliminar(c.getId());
                    listaContactos.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, listaContactos.size());
                } else if (item.getTitle().equals("Editar")) {
                    Intent intent = new Intent(context, DetalleActivity.class);
                    intent.putExtra("contacto", c);
                    context.startActivity(intent);
                }
                return true;
            }
        });
        popup.show();
    }

    @Override
    public int getItemCount() { return listaContactos.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvTelefono;
        ImageView imgFoto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreItem);
            tvTelefono = itemView.findViewById(R.id.tvTelefonoItem);
            imgFoto = itemView.findViewById(R.id.imgFotoItem);
        }
    }
}
