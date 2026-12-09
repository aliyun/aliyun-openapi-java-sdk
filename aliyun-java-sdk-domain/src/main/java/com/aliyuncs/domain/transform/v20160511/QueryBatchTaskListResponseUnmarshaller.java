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

import java.util.ArrayList;
import java.util.List;

import com.aliyuncs.domain.model.v20160511.QueryBatchTaskListResponse;
import com.aliyuncs.domain.model.v20160511.QueryBatchTaskListResponse.TaskInfo;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryBatchTaskListResponseUnmarshaller {

	public static QueryBatchTaskListResponse unmarshall(QueryBatchTaskListResponse queryBatchTaskListResponse, UnmarshallerContext _ctx) {
		
		queryBatchTaskListResponse.setRequestId(_ctx.stringValue("QueryBatchTaskListResponse.RequestId"));
		queryBatchTaskListResponse.setPrePage(_ctx.booleanValue("QueryBatchTaskListResponse.PrePage"));
		queryBatchTaskListResponse.setCurrentPageNum(_ctx.integerValue("QueryBatchTaskListResponse.CurrentPageNum"));
		queryBatchTaskListResponse.setPageSize(_ctx.integerValue("QueryBatchTaskListResponse.PageSize"));
		queryBatchTaskListResponse.setTotalPageNum(_ctx.integerValue("QueryBatchTaskListResponse.TotalPageNum"));
		queryBatchTaskListResponse.setTotalItemNum(_ctx.integerValue("QueryBatchTaskListResponse.TotalItemNum"));
		queryBatchTaskListResponse.setNextPage(_ctx.booleanValue("QueryBatchTaskListResponse.NextPage"));

		List<TaskInfo> data = new ArrayList<TaskInfo>();
		for (int i = 0; i < _ctx.lengthValue("QueryBatchTaskListResponse.Data.Length"); i++) {
			TaskInfo taskInfo = new TaskInfo();
			taskInfo.setTaskNo(_ctx.stringValue("QueryBatchTaskListResponse.Data["+ i +"].TaskNo"));
			taskInfo.setTaskNum(_ctx.integerValue("QueryBatchTaskListResponse.Data["+ i +"].TaskNum"));
			taskInfo.setCreateTime(_ctx.stringValue("QueryBatchTaskListResponse.Data["+ i +"].CreateTime"));
			taskInfo.setTaskType(_ctx.stringValue("QueryBatchTaskListResponse.Data["+ i +"].TaskType"));
			taskInfo.setTaskStatus(_ctx.stringValue("QueryBatchTaskListResponse.Data["+ i +"].TaskStatus"));
			taskInfo.setClientip(_ctx.stringValue("QueryBatchTaskListResponse.Data["+ i +"].Clientip"));

			data.add(taskInfo);
		}
		queryBatchTaskListResponse.setData(data);
	 
	 	return queryBatchTaskListResponse;
	}
}