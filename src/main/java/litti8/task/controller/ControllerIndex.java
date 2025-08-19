package litti8.task.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import litti8.task.model.Task;
import litti8.task.service.ServiceTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class ControllerIndex implements Initializable {

    private static final Logger logger = LoggerFactory.getLogger(ControllerIndex.class);

    @FXML
    private TextField taskNameText;
    @FXML
    private TextField taskResponsibleText;
    @FXML
    private TextField taskStatusText;

    private Integer internalTaskId;

    @Autowired
    private ServiceTask serviceTask;

    @FXML
    public TableView<Task> tableTask;
    @FXML
    public TableColumn<Task, Integer> taskIdColumn;
    @FXML
    public TableColumn<Task, String> taskNameColumn;
    @FXML
    public TableColumn<Task, String> taskResponsibleColumn;
    @FXML
    public TableColumn<Task, String> taskStatusColumn;

    private final ObservableList<Task> taskList =
            FXCollections.observableArrayList();



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tableTask.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        setColumns();
        getTasks();
    }

    private void setColumns() {

        taskIdColumn.setCellValueFactory(new PropertyValueFactory<>("taskId"));
        taskNameColumn.setCellValueFactory(new PropertyValueFactory<>("taskName"));
        taskResponsibleColumn.setCellValueFactory(new PropertyValueFactory<>("responsible"));
        taskStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void getTasks() {

        logger.info("run get tasks..");
        taskList.clear();
        taskList.addAll(serviceTask.getTask());
        tableTask.setItems(taskList);
    }

    public void addTask() {

        if(taskNameText.getText().isEmpty()){
            showMessage("Validation Error", "You must provide the name fo the task");
            taskNameText.requestFocus();
            return;
        }
        else{

            var task = new Task();
            collectDataForm(task);
            task.setTaskId(null);
            serviceTask.saveTask(task);
            showMessage("Information", "Task Added Successfully");
            cleanForm();
            getTasks();
        }
    }

    public void fillFormWithTask() {

        var task = tableTask.getSelectionModel().getSelectedItem();

        if (task != null) {

            internalTaskId = task.getTaskId();
            taskNameText.setText(task.getTaskName());
            taskResponsibleText.setText(task.getResponsible());
            taskStatusText.setText(task.getStatus());

        }
    }

    public void updateTask() {

        if(internalTaskId == null) {

            showMessage("Information", "Select one task");
            return;
        }

        if(taskNameText.getText().trim().isEmpty()){

            showMessage("Validation Error", "You must provide the name of the task");
            return;
        }

        Task task = new Task();
        collectDataForm(task);
        serviceTask.saveTask(task);
        showMessage("Information", "task updated successfully");
        cleanForm();
        getTasks();

    }

    private void collectDataForm(Task task){

        if(internalTaskId != null)
            task.setTaskId(internalTaskId);

        task.setTaskName(taskNameText.getText());
        task.setResponsible(taskResponsibleText.getText());
        task.setStatus(taskStatusText.getText());

    }

    public void deleteTask() {

        var task = tableTask.getSelectionModel().getSelectedItem();

        if(task != null && internalTaskId != null) {

            logger.info("Record to delete: {}", task.toString());
            serviceTask.deleteTask(task);
            showMessage("Information",
                    "Task with %d has been deleted".formatted(task.getTaskId()));
            cleanForm();
            getTasks();
        } else {

            showMessage("Error", "no task has been selected");
        }
    }

    private void showMessage(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void cleanForm() {

        internalTaskId = null;
        taskNameText.clear();
        taskResponsibleText.clear();
        taskStatusText.clear();
    }
}
