package com.example.payslice.ui.home.viewModel.conto;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.payslice.model.Conto;
import com.example.payslice.repository.ContoRepository;

import java.util.List;

public class ContoViewModel extends ViewModel {

    private final ContoRepository contoRepository;
    private final LiveData<List<Conto>> contiLiveData;

    public ContoViewModel(ContoRepository contoRepository) {
        this.contoRepository = contoRepository;
        this.contiLiveData = contoRepository.getAllConti(); // Ottieni la lista di conti dal repository
    }

    // Restituisce tutti i conti
    public LiveData<List<Conto>> getConti() {
        return contiLiveData;
    }

    // Inserisce un nuovo conto
    public void insertConto(String nome, double importo, boolean inTotale) {
        Conto conto = new Conto(nome, importo, inTotale);
        contoRepository.insert(conto);
    }

    // Restituisce un conto per ID
    public LiveData<Conto> getContoById(int contoId) {
        return contoRepository.getContoById(contoId);
    }

    // Aggiorna un conto
    public void updateConto(int contoId, String nome, double importo, boolean inTotale) {
        Conto conto = new Conto();
        conto.setId(contoId);
        conto.setNome(nome);
        conto.setImporto(importo);
        conto.setInTotale(inTotale);
        contoRepository.update(conto);
    }

    // Elimina un conto
    public void deleteContoById(int contoId) {
        contoRepository.deleteById(contoId);
    }

    // Calcola il totale dei conti che sono segnati come "inTotale"
    public double getTotaleConsiderato() {
        // Ottieni i conti dalla LiveData
        List<Conto> conti = contiLiveData.getValue();

        if (conti == null || conti.isEmpty()) {
            return 0.0; // Se la lista è vuota, restituisci 0.0
        }

        double totale = 0.0;
        // Somma gli importi dei conti che hanno "inTotale" impostato a true
        for (Conto conto : conti) {
            if (conto.getInTotale()) {
                totale += conto.getImporto();
            }
        }
        return totale; // Restituisci il totale
    }

    public void aggiornaSaldoConto(int contoId, double importo, boolean isEntrata) {
        contoRepository.aggiornaSaldoConto(contoId, importo, isEntrata);
    }
}
