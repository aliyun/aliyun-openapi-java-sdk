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

import com.aliyuncs.domain.model.v20160511.QueryBatchTaskDetailListResponse;
import com.aliyuncs.domain.model.v20160511.QueryBatchTaskDetailListResponse.TaskDetail;
import com.aliyuncs.transform.UnmarshallerContext;


public class QueryBatchTaskDetailListResponseUnmarshaller {

	public static QueryBatchTaskDetailListResponse unmarshall(QueryBatchTaskDetailListResponse queryBatchTaskDetailListResponse, UnmarshallerContext _ctx) {
		
		queryBatchTaskDetailListResponse.setRequestId(_ctx.stringValue("QueryBatchTaskDetailListResponse.RequestId"));
		queryBatchTaskDetailListResponse.setPrePage(_ctx.booleanValue("QueryBatchTaskDetailListResponse.PrePage"));
		queryBatchTaskDetailListResponse.setCurrentPageNum(_ctx.integerValue("QueryBatchTaskDetailListResponse.CurrentPageNum"));
		queryBatchTaskDetailListResponse.setPageSize(_ctx.integerValue("QueryBatchTaskDetailListResponse.PageSize"));
		queryBatchTaskDetailListResponse.setTotalPageNum(_ctx.integerValue("QueryBatchTaskDetailListResponse.TotalPageNum"));
		queryBatchTaskDetailListResponse.setTotalItemNum(_ctx.integerValue("QueryBatchTaskDetailListResponse.TotalItemNum"));
		queryBatchTaskDetailListResponse.setNextPage(_ctx.booleanValue("QueryBatchTaskDetailListResponse.NextPage"));

		List<TaskDetail> data = new ArrayList<TaskDetail>();
		for (int i = 0; i < _ctx.lengthValue("QueryBatchTaskDetailListResponse.Data.Length"); i++) {
			TaskDetail taskDetail = new TaskDetail();
			taskDetail.setTryCount(_ctx.integerValue("QueryBatchTaskDetailListResponse.Data["+ i +"].TryCount"));
			taskDetail.setDomainName(_ctx.stringValue("QueryBatchTaskDetailListResponse.Data["+ i +"].DomainName"));
			taskDetail.setTaskNo(_ctx.stringValue("QueryBatchTaskDetailListResponse.Data["+ i +"].TaskNo"));
			taskDetail.setTaskType(_ctx.stringValue("QueryBatchTaskDetailListResponse.Data["+ i +"].TaskType"));
			taskDetail.setErrorMsg(_ctx.stringValue("QueryBatchTaskDetailListResponse.Data["+ i +"].ErrorMsg"));
			taskDetail.setUpdateTime(_ctx.stringValue("QueryBatchTaskDetailListResponse.Data["+ i +"].UpdateTime"));
			taskDetail.setTaskStatus(_ctx.stringValue("QueryBatchTaskDetailListResponse.Data["+ i +"].TaskStatus"));

			data.add(taskDetail);
		}
		queryBatchTaskDetailListResponse.setData(data);
	 
	 	return queryBatchTaskDetailListResponse;
	}
}