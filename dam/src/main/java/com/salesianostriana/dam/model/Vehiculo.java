package com.salesianostriana.dam.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
@Entity
public class Vehiculo {
    @Id
    @GeneratedValue

    private Long id;
    private String matricula;
    private String modelo;
    private String kmActuales;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private EstadoVehiculo estado = EstadoVehiculo.DISPONIBLE;

    @Builder.Default
    @OneToMany(mappedBy = "vehiculo", fetch = FetchType.LAZY)
    private List<Asignacion> asignaciones = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "vehiculo", fetch = FetchType.LAZY)
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    public void añadirMantenimiento(Mantenimiento mantenimiento) {
        if (mantenimiento != null && !mantenimientos.contains(mantenimiento)) {
            mantenimientos.add(mantenimiento);
            mantenimiento.setVehiculo(this);
        }
    }

    public void quitarMantenimiento(Mantenimiento mantenimiento) {
        if (mantenimiento != null && mantenimientos.remove(mantenimiento)) {
            mantenimiento.setVehiculo(null);
        }
    }


    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Vehiculo vehiculo = (Vehiculo) o;
        return getId() != null && Objects.equals(getId(), vehiculo.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
