package com.haldia.db.contracts.interfaces.user;


import com.haldia.db.contracts.entities.teams.EmployeeHierarchy;
import com.haldia.db.contracts.entities.user.EmployeeLevel;

import java.util.ArrayList;
import java.util.List;

public class EmployeeHierarchyService {

    private EmployeeHierarchy root;  // Loaded at application startup

    public EmployeeHierarchyService(EmployeeHierarchy rootHierarchy) {
        this.root = rootHierarchy;
    }

    /**
     * -------------------------------------------------------------
     * 1. FIND NODE BY (authId, role)
     * -------------------------------------------------------------
     */
    private EmployeeHierarchy findNode(EmployeeHierarchy current,
                                       String authId,
                                       EmployeeLevel role) {
        if (current == null) return null;

        if (current.getAuthId().equals(authId) && current.getLevel() == role) {
            return current;
        }

        if (current.getHierarchies() != null) {
            for (EmployeeHierarchy child : current.getHierarchies()) {
                EmployeeHierarchy match = findNode(child, authId, role);
                if (match != null) return match;
            }
        }

        return null;
    }

    /**
     * -------------------------------------------------------------
     * 2. GET ALL CHILDREN OF (authId, role) → RECURSIVE
     * -------------------------------------------------------------
     */
    public List<EmployeeHierarchy> getAllChildren(String authId, EmployeeLevel role) {
        EmployeeHierarchy node = findNode(root, authId, role);
        List<EmployeeHierarchy> result = new ArrayList<>();

        if (node == null) return result;

        collectChildren(node, result);
        return result;
    }

    private void collectChildren(EmployeeHierarchy node, List<EmployeeHierarchy> list) {
        if (node.getHierarchies() == null) return;

        for (EmployeeHierarchy child : node.getHierarchies()) {
            list.add(child);
            collectChildren(child, list);
        }
    }

    /**
     * -------------------------------------------------------------
     * 3. FIND MANAGER (PARENT NODE) OF (authId, role)
     * -------------------------------------------------------------
     */
    public EmployeeHierarchy getManager(String authId, EmployeeLevel role) {
        return findParent(root, null, authId, role);
    }

    private EmployeeHierarchy findParent(EmployeeHierarchy current,
                                         EmployeeHierarchy parent,
                                         String authId,
                                         EmployeeLevel role) {
        if (current == null) return null;

        if (current.getAuthId().equals(authId) && current.getLevel() == role) {
            return parent;
        }

        if (current.getHierarchies() != null) {
            for (EmployeeHierarchy child : current.getHierarchies()) {
                EmployeeHierarchy result =
                        findParent(child, current, authId, role);

                if (result != null) return result;
            }
        }

        return null;
    }
}
