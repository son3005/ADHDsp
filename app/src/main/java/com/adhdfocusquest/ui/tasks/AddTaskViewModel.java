package com.adhdfocusquest.ui.tasks;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.data.repository.TaskRepository;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;

public class AddTaskViewModel extends AndroidViewModel {

    private final TaskRepository taskRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();

    public AddTaskViewModel(@NonNull Application application) {
        super(application);
        taskRepository = new TaskRepository(application);
    }

    public LiveData<Long> insertTask(Task task) {
        MutableLiveData<Long> result = new MutableLiveData<>();

        disposables.add(
                taskRepository.insertTask(task)
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                result::setValue,
                                error -> result.setValue(-1L)));

        return result;
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.dispose();
    }
}
