/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.aliyuncs.domain.transform.v20160511;

import com.aliyuncs.domain.model.v20160511.SaveTaskForUpdatingContactByTempateIdResponse;
import com.aliyuncs.transform.UnmarshallerContext;


public class SaveTaskForUpdatingContactByTempateIdResponseUnmarshaller {

	public static SaveTaskForUpdatingContactByTempateIdResponse unmarshall(SaveTaskForUpdatingContactByTempateIdResponse saveTaskForUpdatingContactByTempateIdResponse, UnmarshallerContext _ctx) {
		
		saveTaskForUpdatingContactByTempateIdResponse.setRequestId(_ctx.stringValue("SaveTaskForUpdatingContactByTempateIdResponse.RequestId"));
		saveTaskForUpdatingContactByTempateIdResponse.setTaskNo(_ctx.stringValue("SaveTaskForUpdatingContactByTempateIdResponse.TaskNo"));
		saveTaskForUpdatingContactByTempateIdResponse.setSuccess(_ctx.booleanValue("SaveTaskForUpdatingContactByTempateIdResponse.Success"));
	 
	 	return saveTaskForUpdatingContactByTempateIdResponse;
	}
}