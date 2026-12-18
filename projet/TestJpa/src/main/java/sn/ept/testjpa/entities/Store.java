package sn.ept.testjpa.entities;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "store", catalog = "boutique")
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "store_id", nullable = false, columnDefinition = "tinyint unsigned")
    private Integer storeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_staff_id")
    private Staff managerStaff;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;

    @Column(name = "last_update", nullable = false, insertable = false, updatable = false)
    private Instant lastUpdate;

    public Integer getStoreId() { return storeId; }
    public void setStoreId(Integer storeId) { this.storeId = storeId; }

    public Staff getManagerStaff() { return managerStaff; }
    public void setManagerStaff(Staff managerStaff) { this.managerStaff = managerStaff; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public Instant getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(Instant lastUpdate) { this.lastUpdate = lastUpdate; }

}
