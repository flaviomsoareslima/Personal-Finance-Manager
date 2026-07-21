package pt.flaviolima.manager.finance.model;

import jakarta.persistence.*;


@Entity
public class RecurringUnitsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;
    @Column(name = "type_recurring_unit", nullable = false)
    private String typeRecurringUnit;

    public RecurringUnitsModel() {
    }

    public RecurringUnitsModel(long id, String typeRecurringUnit) {
        this.id = id;
        this.typeRecurringUnit = typeRecurringUnit;

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTypeRecurringUnit() {
        return typeRecurringUnit;
    }

    public void setTypeRecurringUnit(String typeRecurringUnit) {
        this.typeRecurringUnit = typeRecurringUnit;
    }
}
