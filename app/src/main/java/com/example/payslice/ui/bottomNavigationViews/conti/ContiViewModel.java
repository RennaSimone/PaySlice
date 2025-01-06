package com.example.payslice.ui.bottomNavigationViews.conti;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.payslice.R;
import com.example.payslice.model.Conto;

import java.util.ArrayList;
import java.util.List;

public class ContiViewModel extends ViewModel {

    private final MutableLiveData<List<Conto>> contiLiveData = new MutableLiveData<>();
    private final List<Conto> conti = new ArrayList<>();

    public ContiViewModel() {
        // Aggiungi un conto predefinito
        conti.add(new Conto("Predefinito", R.drawable.badge_conto_predefinito, 0.0));
        contiLiveData.setValue(conti);
    }

    public LiveData<List<Conto>> getConti() {
        return contiLiveData;
    }

    public double getTotaleConsiderato() {
        List<Conto> conti = contiLiveData.getValue();
        if (conti == null || conti.isEmpty()) {
            return 0.0;
        }

        double totale = 0.0;
        for (Conto conto : conti) {
            if (conto.getTotale()) {
                totale += conto.getImporto();
            }
        }
        return totale;
    }

    public void aggiungiConto(Conto conto) {
        conti.add(conto);
        contiLiveData.setValue(conti);
    }

}
