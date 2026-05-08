package com.angelfidelino.restassured;


import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang3.ObjectUtils;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> s3 = SetUtils.hashSet("Zero");//new HashSet<>() {{add("zero");}};
        Set<String> s4 = new HashSet<>() {{
            add("one");
            add("two");
            add("two");
        }};
        final Iterator<String> iterator = s4.iterator();
        System.out.println("next: "+ iterator.next());
        System.out.println("next: "+ iterator.next());

        combineLineItemIds(s3,s4);

        //s4.addAll(ObjectUtils.defaultIfNull(s3, new HashSet<String>()));
       //ObjectUtils.defaultIfNull(s3, new HashSet<String>()).addAll(s4);

        final Collection<String> union = CollectionUtils.union(s3, s4);

        System.out.println(union);

    }

    private static void combineLineItemIds(Set<String> currentLineItemIds, Set<String> newLineItemIds) {
        if (newLineItemIds==null)
            return;
        if (currentLineItemIds!=null) {
            currentLineItemIds.addAll(newLineItemIds);
        } else {
            currentLineItemIds=newLineItemIds;
        }
    }
}
