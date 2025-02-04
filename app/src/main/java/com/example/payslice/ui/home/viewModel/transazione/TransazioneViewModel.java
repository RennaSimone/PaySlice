package com.example.payslice.ui.home.viewModel.transazione;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.payslice.model.Categoria;
import com.example.payslice.model.Conto;
import com.example.payslice.model.Transazione;
import com.example.payslice.repository.conto.TransazioneRepository;

import java.util.Date;
import java.util.List;

public class TransazioneViewModel extends ViewModel {

    private final TransazioneRepository transazioneRepository;
    private final MutableLiveData<List<Transazione>> transazioni = new MutableLiveData<>();
    private final MutableLiveData<Categoria> categoriaSelezionata = new MutableLiveData<>();
    private MutableLiveData<Date> dataSelezionata = new MutableLiveData<>();

    public TransazioneViewModel(TransazioneRepository transazioneRepository) {
        this.transazioneRepository = transazioneRepository;
    }

    public LiveData<List<Transazione>> getTransazioni() {
        return transazioni;
    }

    public void loadTransazioni(String tipo) {
        transazioneRepository.getTransazioniByTipo(tipo).observeForever(transazioni::setValue);
    }

    // Restituisce un conto per ID
    public LiveData<Transazione> getTransazioneById(int transazioneId) {
        return transazioneRepository.getTransazioneById(transazioneId);
    }

    // Metodo per recuperare tutte le transazioni associate a una specifica categoria
    public LiveData<List<Transazione>> getTransazioniByCategoriaId(int categoriaId) {
        return transazioneRepository.getTransazioniByCategoriaId(categoriaId);
    }

    // Restituisce la categoria selezionata
    public LiveData<Categoria> getCategoriaSelezionata() {
        return categoriaSelezionata;
    }

    // Metodo per aggiungere la categoria selezionata a una transazione
    public void salvaCategoriaPerTransazione(Transazione transazione) {
        Categoria categoria = categoriaSelezionata.getValue();
        if (categoria != null) {
            transazione.setCategoriaId(categoria.getId()); // Associa l'ID della categoria alla transazione
            transazioneRepository.update(transazione); // Salva la transazione con la categoria associata
        }
    }

    public void insert(Transazione transazione) {
        transazioneRepository.insert(transazione);
    }

    public void update(Transazione transazione) {
        transazioneRepository.update(transazione);
    }

    public void setDataTransazione(Date data) {
        dataSelezionata.setValue(data);
    }

    public LiveData<Date> getDataTransazione() {
        return dataSelezionata;
    }

    public void deleteTransazioneById(int transazioneId) { transazioneRepository.deleteById(transazioneId);}

    public void eliminaTransazioniByContoId(int contoId) {
        transazioneRepository.eliminaTransazioniByContoId(contoId);
    }

    public LiveData<List<Transazione>> getTransazioniByContoId(int contoId) {
        return transazioneRepository.getTransazioniByContoId(contoId);
    }

    public  LiveData<List<Transazione>> getTransazioniOrderedByData() {
        return transazioneRepository.getTransazioniOrderedByData();
    }
}
