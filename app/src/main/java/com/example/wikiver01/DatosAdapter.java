package com.example.wikiver01.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.wikiver01.R;
import com.example.wikiver01.modelos.Enemigo;
import com.example.wikiver01.modelos.ItemJuego;
import com.example.wikiver01.modelos.MetroidvaniaData;
import com.example.wikiver01.modelos.Mision;
import com.example.wikiver01.modelos.Zonas;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DatosAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private int tipoActual = -1;

    public void setTipoActual(int tipo) {
        this.tipoActual = tipo;
        notifyDataSetChanged();
    }

    private final Context context;
    private final List<MetroidvaniaData> listaActual;

    public DatosAdapter(Context context) {
        this.context = context;
        this.listaActual = new ArrayList<>();
    }

    public void setDatos(List<? extends MetroidvaniaData> nuevaLista) {
        this.listaActual.clear();
        if (nuevaLista != null) {
            this.listaActual.addAll(nuevaLista);
        }
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        if (listaActual.isEmpty()) {
            return tipoActual;
        }

        return listaActual.get(position).getViewType();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        if (viewType == MetroidvaniaData.TYPE_ITEM) {
            View itemView = inflater.inflate(R.layout.item_juego_card, parent, false);
            return new ItemViewHolder(itemView);
        }
        else if (viewType == MetroidvaniaData.TYPE_ENEMIGO) {
            View enemyView = inflater.inflate(R.layout.item_enemigo_card, parent, false);
            return new EnemigoViewHolder(enemyView);
        } else if (viewType == MetroidvaniaData.TYPE_ZONA) {
            View zonasView = inflater.inflate(R.layout.item_zona_card, parent, false);
            return new ZonasViewHolder(zonasView);
        } else if (viewType == MetroidvaniaData.TYPE_MISION) {
            View misionView = inflater.inflate(R.layout.item_mision_card, parent, false);
            return new MisionViewHolder(misionView);
        }

        throw new IllegalArgumentException("Tipo de vista desconocido: " + viewType);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MetroidvaniaData data = listaActual.get(position);

        if (holder instanceof ItemViewHolder) {
            if (data instanceof ItemJuego) {
                ItemViewHolder itemHolder = (ItemViewHolder) holder;
                ItemJuego item = (ItemJuego) data;
                bindItemData(itemHolder, item);
            }
        }
        else if (holder instanceof EnemigoViewHolder) {
            if (data instanceof Enemigo) {
                EnemigoViewHolder enemigoHolder = (EnemigoViewHolder) holder;
                Enemigo enemigo = (Enemigo) data;
                bindEnemigoData(enemigoHolder, enemigo);
            }
        } else if(holder instanceof ZonasViewHolder) {
            if (data instanceof Zonas) {
                ZonasViewHolder zonasHolder = (ZonasViewHolder) holder;
                Zonas zonas = (Zonas) data;
                bindZonasData(zonasHolder, zonas);
            }
        } else if(holder instanceof MisionViewHolder) {
            if (data instanceof Mision) {
                MisionViewHolder misionHolder = (MisionViewHolder) holder;
                Mision mision = (Mision) data;
                bindMisionData(misionHolder, mision);
            }
        }
    }
    private void bindItemData(ItemViewHolder holder, ItemJuego item) {
        holder.txtNombre.setText(item.getNombre());
        holder.txtTipo.setText("Tipo: " + item.getTipo());

        if (item.getTipo().equals("Amuleto")){
            Glide.with(context)
                    .load("https://images.vexels.com/media/users/3/208368/isolated/preview/2ac2fc95b504bd4c92d2663cf89406fd-ilustracion-de-amuleto-de-nazar.png")
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(holder.imageViewItemIcon);
        } else if (item.getTipo().equals("Arma")) {
            Glide.with(context)
                    .load("https://static.vecteezy.com/system/resources/thumbnails/011/117/398/small/two-handed-great-iron-sword-with-transparent-background-free-png.png")
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(holder.imageViewItemIcon);
        } else if (item.getTipo().equals("Herramienta")) {
            Glide.with(context)
                    .load("https://static.vecteezy.com/system/resources/thumbnails/068/705/291/small/settings-icon-gear-and-wrench-for-configuration-or-tools-free-png.png")
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(holder.imageViewItemIcon);
        } else if (item.getTipo().equals("Habilidad")) {
            Glide.with(context)
                    .load("https://static.vecteezy.com/system/resources/thumbnails/041/317/303/small/skills-abilities-people-png.png")
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(holder.imageViewItemIcon);
        } else if (item.getTipo().equals("Equipamiento")) {
            Glide.with(context)
                    .load("https://static.vecteezy.com/system/resources/thumbnails/024/279/471/small/backpack-watercolor-element-png.png")
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(holder.imageViewItemIcon);
        }

        holder.layoutAtributos.removeAllViews();
        if (item.getAtributos() != null) {
            for (Map.Entry<String, String> entry : item.getAtributos().entrySet()) {
                TextView attributeView = new TextView(context);
                attributeView.setText(entry.getKey() + ": " + entry.getValue());
                attributeView.setTextSize(14);
                attributeView.setTextColor(context.getResources().getColor(android.R.color.background_dark));
                holder.layoutAtributos.addView(attributeView);
            }
        }
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Detalle de: " + item.getNombre(), Toast.LENGTH_SHORT).show();
        });
    }

    private void bindEnemigoData(EnemigoViewHolder holder, Enemigo enemigo) {
        holder.txtNombreEnemigo.setText(enemigo.getNombre());
        holder.txtDificultad.setText("Dificultad: " + enemigo.getNiveldificultad());
        holder.txtDescripcion.setText(enemigo.getDescripcion());
        Glide.with(context)
                .load("https://static.vecteezy.com/system/resources/thumbnails/019/787/016/small/fire-icon-on-transparent-background-free-png.png")
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.imageViewEnemigoIcono);

        if (enemigo.getNiveldificultad() == 1){
            String colorHex = "#FF9999";
            int colorInt = Color.parseColor(colorHex);
            holder.imageViewEnemigoIcono.setColorFilter(colorInt, PorterDuff.Mode.SRC_IN);
        } else if (enemigo.getNiveldificultad() == 2){
            String colorHex = "#FF4444";
            int colorInt = Color.parseColor(colorHex);
            holder.imageViewEnemigoIcono.setColorFilter(colorInt, PorterDuff.Mode.SRC_IN);
        } else if (enemigo.getNiveldificultad() == 3){
            String colorHex = "#CC0000";
            int colorInt = Color.parseColor(colorHex);
            holder.imageViewEnemigoIcono.setColorFilter(colorInt, PorterDuff.Mode.SRC_IN);
        } else if (enemigo.getNiveldificultad() == 4){
            String colorHex = "#990000";
            int colorInt = Color.parseColor(colorHex);
            holder.imageViewEnemigoIcono.setColorFilter(colorInt, PorterDuff.Mode.SRC_IN);
        } else if (enemigo.getNiveldificultad() == 5){
            String colorHex = "#660000";
            int colorInt = Color.parseColor(colorHex);
            holder.imageViewEnemigoIcono.setColorFilter(colorInt, PorterDuff.Mode.SRC_IN);
        } else if (enemigo.getNiveldificultad() == 6){
            String colorHex = "#4B0000";
            int colorInt = Color.parseColor(colorHex);
            holder.imageViewEnemigoIcono.setColorFilter(colorInt, PorterDuff.Mode.SRC_IN);
        }

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Enemigo: " + enemigo.getNombre(), Toast.LENGTH_SHORT).show();
        });
    }

    private void bindZonasData(ZonasViewHolder holder, Zonas zonas) {
        holder.txtNombreZona.setText(zonas.getNombre());
        holder.txtDescripcionZona.setText("Descripcion: " + zonas.getDescripcion());

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Zona: " + zonas.getNombre(), Toast.LENGTH_SHORT).show();
        });
    }

    private void bindMisionData(MisionViewHolder holder, Mision mision) {
        holder.txtNombreMision.setText(mision.getNombre());
        holder.txtDescripcionMision.setText("Descripcion: " + mision.getDescripcion());

        holder.layoutRequisitos.removeAllViews();
        if (mision.getEstadoRequisito() != null) {
            for (Map.Entry<String, Object> entry : mision.getEstadoRequisito().entrySet()) {
                TextView attributeView = new TextView(context);
                attributeView.setText(entry.getKey() + ": " + entry.getValue());
                attributeView.setTextSize(14);
                attributeView.setTextColor(context.getResources().getColor(android.R.color.background_dark));
                holder.layoutRequisitos.addView(attributeView);
            }
        }

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Mision: " + mision.getNombre(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return listaActual.size();
    }
    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtTipo;
        LinearLayout layoutAtributos;
        ImageView imageViewItemIcon;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombreItem);
            txtTipo = itemView.findViewById(R.id.txtTipoItem);
            layoutAtributos = itemView.findViewById(R.id.layoutAtributos);
            imageViewItemIcon = itemView.findViewById(R.id.imageViewItemIcon);
        }
    }

    public static class EnemigoViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreEnemigo, txtDificultad, txtDescripcion;
        ImageView imageViewEnemigoIcono;

        public EnemigoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreEnemigo = itemView.findViewById(R.id.txtNombreEnemigo);
            txtDificultad = itemView.findViewById(R.id.txtDificultadEnemigo);
            txtDescripcion = itemView.findViewById(R.id.txtDescripcionEnemigo);
            imageViewEnemigoIcono = itemView.findViewById(R.id.imageViewEnemigoIcono);
        }
    }

    public static class ZonasViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreZona, txtDescripcionZona;
        //LinearLayout layoutAtributos;

        public ZonasViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreZona = itemView.findViewById(R.id.txtNombreZona);
            txtDescripcionZona = itemView.findViewById(R.id.txtDescripcionZona);
            //layoutAtributos = itemView.findViewById(R.id.layoutAtributos);
        }
    }

    public static class MisionViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombreMision, txtDescripcionMision;
        LinearLayout layoutRequisitos;

        public MisionViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombreMision = itemView.findViewById(R.id.txtNombreMision);
            txtDescripcionMision = itemView.findViewById(R.id.txtDescripcionMision);
            layoutRequisitos = itemView.findViewById(R.id.layoutRequisitos);
        }
    }
}
