package pt.flaviolima.manager.finance.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RecurringUnitsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_recurring_unit", nullable = false, unique = true)
    private RecurringUnit typeRecurringUnit;

    public RecurringUnitsModel() {
    }

    public RecurringUnitsModel(RecurringUnit typeRecurringUnit) {
        this.typeRecurringUnit = typeRecurringUnit;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public RecurringUnit getTypeRecurringUnit() {
        return typeRecurringUnit;
    }

    public void setTypeRecurringUnit(RecurringUnit typeRecurringUnit) {
        this.typeRecurringUnit = typeRecurringUnit;
    }
}
