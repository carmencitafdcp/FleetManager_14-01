package com.salesianostriana.dam.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.proxy.HibernateProxy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class Taller {
    @Id
    @GeneratedValue

    private Long id;
    private String nombre;
    private String ciudad;

    @Builder.Default
    @OneToMany(mappedBy = "taller", fetch = FetchType.LAZY)
    private List<Mantenimiento> mantenimientos = new ArrayList<>();


    public void añadirMantenimiento(Mantenimiento mantenimiento) {
        if (mantenimiento != null && !mantenimientos.contains(mantenimiento)) {
            mantenimientos.add(mantenimiento);
            mantenimiento.setTaller(this);
        }
    }

    public void borrarMantenimiento(Mantenimiento mantenimiento) {
        if (mantenimiento != null && mantenimientos.remove(mantenimiento)) {
            mantenimiento.setTaller(null);
        }
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Taller taller = (Taller) o;
        return getId() != null && Objects.equals(getId(), taller.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
