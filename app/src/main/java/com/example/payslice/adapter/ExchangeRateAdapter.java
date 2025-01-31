package com.example.payslice.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.payslice.R;
import com.example.payslice.model.ExchangeRate;
import java.util.List;

public class ExchangeRateAdapter extends RecyclerView.Adapter<ExchangeRateAdapter.ViewHolder> {
    private final List<ExchangeRate> exchangeRates;

    public ExchangeRateAdapter(List<ExchangeRate> exchangeRates) {
        this.exchangeRates = exchangeRates;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exchange_rate, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ExchangeRate exchangeRate = exchangeRates.get(position);
        Log.d("ADAPTER_DATA", "Binding Currency: " + exchangeRate.getCurrency() + ", Rate: " + exchangeRate.getRate());
        holder.currencyTextView.setText(exchangeRate.getCurrency());
        holder.rateTextView.setText(String.valueOf(exchangeRate.getRate()));
    }

    @Override
    public int getItemCount() {
        return exchangeRates.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView currencyTextView, rateTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            currencyTextView = itemView.findViewById(R.id.textView_currency);
            rateTextView = itemView.findViewById(R.id.textView_rate);
        }
    }
}