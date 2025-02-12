package com.example.payslice.ui.home.viewModel.transazione;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.payslice.model.Categoria;
import com.example.payslice.model.Transazione;
import com.example.payslice.repository.TransazioneRepository;

import java.util.Date;
import java.util.List;

public class TransazioneViewModel extends ViewModel {

    private final TransazioneRepository transazioneRepository;
    private final MutableLiveData<List<Transazione>> transazioni = new MutableLiveData<>();
    private MutableLiveData<Date> dataSelezionata = new MutableLiveData<>();

    public TransazioneViewModel(TransazioneRepository transazioneRepository) {
        this.transazioneRepository = transazioneRepository;
    }

    public LiveData<List<Transazione>> getTransazioni() {
        return transazioni;
    }

    // Restituisce un conto per ID
    public LiveData<Transazione> getTransazioneById(int transazioneId) {
        return transazioneRepository.getTransazioneById(transazioneId);
    }

    // Metodo per recuperare tutte le transazioni associate a una specifica categoria
    public LiveData<List<Transazione>> getTransazioniByCategoriaId(int categoriaId) {
        return transazioneRepository.getTransazioniByCategoriaId(categoriaId);
    }

    public void insert(String nome, int categoriaId, String tipo,
                       int contoId, Date data, double importo) {
        Transazione transazione = new Transazione(nome, categoriaId, tipo, contoId, data, importo);
        transazioneRepository.insert(transazione);
    }

    public void update(int transazioneId, String nome, int categoriaId, String tipo,
                       int contoId, Date data, double importo) {
        Transazione transazione = new Transazione();
        transazione.setId(transazioneId);
        transazione.setNome(nome);
        transazione.setImporto(importo);
        transazione.setCategoriaId(categoriaId);
        transazione.setContoId(contoId);
        transazione.setData(data);
        transazione.setTipo(tipo);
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
