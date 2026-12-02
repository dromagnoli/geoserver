/* (c) 2026 Open Source Geospatial Foundation - all rights reserved
 * This code is licensed under the GPL 2.0 license, available at the root
 * application directory.
 */
package org.geoserver.pgstac;

import tools.jackson.databind.node.ObjectNode;

/** A STAC collection as stored in PgSTAC, as a view over its JSON. */
public class StacCollection extends StacDocument {

    /** The workspaces publishing the collection, as a CQL2 property of a collection search; none for all of them. */
    public static final String WORKSPACES = GEOSERVER + ".workspaces";

    /** A view over {@code json}. */
    public StacCollection(ObjectNode json) {
        super(json);
    }
}
