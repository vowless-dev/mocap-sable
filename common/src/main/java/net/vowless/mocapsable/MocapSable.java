package net.vowless.mocapsable;

import net.mt1006.mocap.api.v1.MocapAPI;
import net.mt1006.mocap.api.v1.extension.MocapExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Records on which structures of Sable players stand and how these structures move. */
public class MocapSable
{
	public static final String MOD_ID = "mocap_sable";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static void init()
	{
		MocapAPI.executeAfterInit(() ->
		{
			MocapExtension extension = MocapAPI.registerExtension(MOD_ID, (short)1);
			if (extension == null) { LOGGER.error("Failed to register mocap extension!"); return; }
			extension.registerStateAction(0, (reader, data) -> new StructurePose(reader), StructurePose::fromEntity);
			extension.registerStateAction(1, (reader, data) -> new StructurePosition(reader), StructurePosition::fromEntity);
		});
	}
}
