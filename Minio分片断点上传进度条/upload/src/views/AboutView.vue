<template>
	<div class="container">
		<h2>上传示例</h2>
		<el-upload class="upload-demo" ref="upload" :on-remove="handleRemove" :on-change="handleFileChange"
			:file-list="uploadFileList" :show-file-list="false" :auto-upload="false" multiple>
			<el-button slot="trigger" type="primary" plain>选择文件</el-button>
			<el-button style="margin-left: 5px;" type="success" @click.stop="handler" plain>上传</el-button>
			<el-button type="danger" @click.stop="clearFileHandler" plain>清空</el-button>
		</el-upload>
		<table style="margin-top: 20px">
			<th style="display:inline-block;font-size: 10px;color: #909399;margin-left: 100px">
				文件名
			</th>
			<th style="display:inline-block;;font-size: 12px;color: #909399;margin-left: 191px;">
				文件大小
			</th>
			<th style="display:inline-block;;font-size: 12px;color: #909399;margin-left: 100px">
				上传进度
			</th>
			<th style="display:inline-block;;font-size: 12px;color: #909399;margin-left: 155px">
				状态
			</th>
		</table>
		<div class="file-list-wrapper">
			<el-collapse>
				<el-collapse-item v-for="(item, index) in uploadFileList" :key="index">
					<template #title>
						<div class="upload-file-item">
							<div class="file-info-item file-name" :title="item.name">{{ item.name }}</div>
							<div class="file-info-item file-size">{{ transformByte(item.size) }}</div>
							<div class="file-info-item file-progress">
								<span class="file-progress-label"></span>
								<el-progress :percentage="item.uploadProgress" class="file-progress-value" />
							</div>
							<div class="file-info-item file-size"><span></span>
								<el-tag v-if="item.status === '等待上传'" size="default" type="info">等待上传</el-tag>
								<el-tag v-else-if="item.status === '校验MD5'" size="default" type="warning">校验MD5</el-tag>
								<el-tag v-else-if="item.status === '正在上传'" size="default">正在上传</el-tag>
								<el-tag v-else-if="item.status === '上传成功'" size="default" type="success">上传完成</el-tag>
								<el-tag v-else size="default">正在上传</el-tag>
							</div>
						</div>
					</template>
					<div class="file-chunk-list-wrapper">
						<el-table :data="item.chunkList" max-height="400" style="width: 100%">
							<el-table-column prop="chunkNumber" label="分片序号" width="180">
							</el-table-column>
							<el-table-column prop="progress" label="上传进度">
								<template v-slot="{ row }">
									<el-progress v-if="!row.status || row.progressStatus === 'normal'"
										:percentage="row.progress" />
									<el-progress v-else :percentage="row.progress" :status="row.progressStatus"
										:text-inside="true" :stroke-width="16" />
								</template>
							</el-table-column>
							<el-table-column prop="status" label="状态" width="180">
							</el-table-column>
						</el-table>
					</div>
				</el-collapse-item>
			</el-collapse>
		</div>
	</div>
</template>
<script setup>
	import {
		checkUpload,
		initUpload,
		mergeUpload,
		uploadFileInfo
	} from "@/api/upload"
	import {
		fileSuffixTypeUtil
	} from "@/utils/FileUtil"
	import axios from 'axios'
	import SparkMD5 from 'spark-md5'
	const transformByte = (size) => {
		console.log(size)
		if (!size) {
			return '0B'
		}
		const unitSize = 1024
		if (size < unitSize) {
			return size + ' B'
		}
		// KB
		if (size < Math.pow(unitSize, 2)) {
			return (size / unitSize).toFixed(2) + ' K';
		}
		// MB
		if (size < Math.pow(unitSize, 3)) {
			return (size / Math.pow(unitSize, 2)).toFixed(2) + ' MB'
		}
		// GB
		if (size < Math.pow(unitSize, 4)) {
			return (size / Math.pow(unitSize, 3)).toFixed(2) + ' GB';
		}
		// TB
		return (size / Math.pow(unitSize, 4)).toFixed(2) + ' TB';
	}
	import {
		ElMessage
	} from 'element-plus'
	import {
		ref,
		onMounted
	} from "vue"
	const FileStatus = {
		wait: '等待上传',
		getMd5: '校验MD5',
		chip: '正在创建序列',
		uploading: '正在上传',
		success: '上传成功',
		error: '上传错误'
	}
	let currentFileIndex = 0
	let uploadFileList = ref([])
	let uploadIdInfo = ref(null)
	let fileIndex = ref(null)
	const clearFileHandler = () => {
		uploadFileList.value = []
		uploadIdInfo.value = null
		fileIndex.value = 0
		currentFileIndex = 0
	}
	const handleRemove = (file, fileList) => {
		uploadFileList.value = fileList
	}
	const handleFileChange = (file, fileList) => {
		initFileProperties(file)
		uploadFileList.value = fileList
	}
	const initFileProperties = (file) => {
		file.chunkList = []
		file.status = FileStatus.wait
		file.progressStatus = 'warning'
		file.uploadProgress = 0
	}
	const handler = () => {
		if (uploadFileList.value.length === 0) {
			ElMessage({
				message: '请先选择文件',
				type: 'warning',
			})
			return
		}
		if (currentFileIndex >= uploadFileList.value.length) {
			ElMessage({
				message: '文件上传成功',
				type: 'success',
			})
			return;
		}
		//当前操作文件
		const currentFile = uploadFileList.value[currentFileIndex]
		console.log("currentFile:-=-----------", currentFile)
		console.log("当前操作文件：", currentFile)
		//debugger
		//更新上传标签
		currentFile.status = FileStatus.getMd5
		currentFile.chunkUploadedList = []
		//截取封面图片
		//this.ScreenshotVideo(currentFile.raw);
		getFileMd5(currentFile.raw, async (md5, totalChunks) => {
			console.log("md5值", md5)
			const checkResult = await checkFileUploadedByMd5(md5)
			console.log("检查是否已上传-->", checkResult)
			if (checkResult.code === 1) {
				//self.$message.success(`上传成功，文件地址：${checkResult.data.url}`)
				console.log('上传成功文件访问地址：' + checkResult.data.url)
				currentFile.status = FileStatus.success
				currentFile.uploadProgress = 100
				//如果此文件上传过，就跳到下一个文件
				currentFileIndex++;
				handler()
				return
			} else if (checkResult.code === 2) { // "上传中" 状态
				// 获取已上传分片列表
				console.log("上传中：", checkResult)
				currentFile.status = FileStatus.uploading
				let chunkUploadedList = checkResult.data.chunkUploadedList
				console.log("chunkUploadedList", chunkUploadedList)
				currentFile.chunkUploadedList = chunkUploadedList
				console.log("成功上传的分片信息", chunkUploadedList)
			} else { // 未上传
				console.log('未上传')
			}
			// 3. 正在创建分片
			currentFile.status = FileStatus.chip;

			//创建分片
			let fileChunks = createFileChunk(currentFile.raw, chunkSize);

			//重命名文件
			//let fileName = this.getNewFileName(currentFile)

			// 获取文件类型
			//let type = currentFile.name.substring(currentFile.name.lastIndexOf(".") + 1)
			let type = fileSuffixTypeUtil(currentFile.name)

			let param = {
				fileName: currentFile.name,
				fileSize: currentFile.size,
				chunkSize: chunkSize,
				chunkNum: totalChunks,
				fileMd5: md5,
				contentType: 'application/octet-stream',
				fileType: type,
				//uploadId:localStorage.getItem("file_upload_id"),
				chunkUploadedList: currentFile.chunkUploadedList //已上传的分片索引+1
			}
			console.log(param)
			// debugger
			// 4. 获取上传url
			let uploadIdInfoResult = await getFileUploadUrls(param)
			//debugger

			let uploadIdInfo = uploadIdInfoResult.data
			console.log("获取上传url-->", uploadIdInfo)

			let uploadUrls = uploadIdInfo.urlList
			currentFile.chunkList = []
			// currentFile.$set('chunkList', [])
			// self.$set(currentFile, 'chunkList', [])

			if (uploadUrls !== undefined) {
				if (fileChunks.length !== uploadUrls.length) {
					ElMessage.error('文件分片上传地址获取错误')
					return
				}
			}
			fileChunks.map((chunkItem, index) => {
				if (currentFile.chunkUploadedList.indexOf(index + 1) !== -1) {
					currentFile.chunkList.push({
						chunkNumber: index + 1,
						chunk: chunkItem,
						uploadUrl: uploadUrls[index],
						progress: 100,
						progressStatus: 'success',
						status: '上传成功'
					})
				} else {
					currentFile.chunkList.push({
						chunkNumber: index + 1,
						chunk: chunkItem,
						uploadUrl: uploadUrls[index],
						progress: 0,
						status: '—'
					})
				}
			})
			console.log("所有分片信息：", currentFile.chunkList)
			let tempFileChunks = []

			currentFile.chunkList.forEach((item) => {
				tempFileChunks.push(item)
			})
			//更新状态
			currentFile.status = FileStatus.uploading
			// 处理分片列表，删除已上传的分片
			tempFileChunks = processUploadChunkList(tempFileChunks)
			console.log("删除已上传的分片-->", tempFileChunks)
			// 5. 上传
			await uploadChunkBase(tempFileChunks)


		})

	}
	/**
	 * 上传分片
	 * @param chunkList
	 * @returns {Promise<unknown>}
	 */
	const uploadChunkBase = (chunkList) => {
		const self = this
		let successCount = 0
		let totalChunks = chunkList.length
		return new Promise((resolve, reject) => {
			const handler = () => {
				if (chunkList.length) {
					const chunkItem = chunkList.shift()
					// 直接上传二进制，不需要构造 FormData，否则上传后文件损坏
					axios.put(chunkItem.uploadUrl, chunkItem.chunk.file, {
							// 上传进度处理
							onUploadProgress: checkChunkUploadProgress(chunkItem),
							headers: {
								'Content-Type': 'application/octet-stream'
							}
						}).then(response => {
							if (response.status === 200) {
								console.log('分片：' + chunkItem.chunkNumber + ' 上传成功')
								successCount++
								// 继续上传下一个分片
								//  debugger
								handler()
							} else {
								console.log('上传失败：' + response.status + '，' + response.statusText)
							}
						})
						.catch(error => {
							// 更新状态
							console.log('分片：' + chunkItem.chunkNumber + ' 上传失败，' + error)
							// 重新添加到队列中
							chunkList.push(chunkItem)
							handler()
						})
				}
				if (successCount >= totalChunks) {
					resolve()
				}
			}
			// 并发
			for (let i = 0; i < simultaneousUploads; i++) {
				handler()
			}
		})
	}
	let simultaneousUploads = 3
	/**
	 * 处理即将上传的分片列表，判断是否有已上传的分片，有则从列表中删除
	 */
	const processUploadChunkList = (chunkList) => {
		const currentFile = uploadFileList.value[currentFileIndex]
		let chunkUploadedList = currentFile.chunkUploadedList
		if (chunkUploadedList === undefined || chunkUploadedList === null || chunkUploadedList.length === 0) {
			return chunkList
		}
		//
		for (let i = chunkList.length - 1; i >= 0; i--) {
			const chunkItem = chunkList[i]
			for (let j = 0; j < chunkUploadedList.length; j++) {
				if (chunkItem.chunkNumber === chunkUploadedList[j]) {
					chunkList.splice(i, 1)
					break
				}
			}
		}
		return chunkList
	}
	/**
	 * 获取直接上传的uri链接
	 * @param fileParam
	 * @returns {Promise<AxiosResponse<any>>}
	 */
	const getFileUploadUrls = (fileParam) => {
		return initUpload(fileParam)
	}
	/**
	 * 文件分片
	 */
	const createFileChunk = (file, size = chunkSize) => {
		const fileChunkList = []
		let count = 0
		while (count < file.size) {
			fileChunkList.push({
				file: file.slice(count, count + size),
			})
			count += size
		}
		return fileChunkList
	}
	/**
	 * 根据MD5查看文件是否上传过
	 * @param md5
	 * @returns {Promise<unknown>}
	 */
	const checkFileUploadedByMd5 = (md5) => {
		return new Promise((resolve, reject) => {
			checkUpload(md5).then(response => {
				console.log("md5-->:", response);
				resolve(response)
			}).catch(error => {
				reject(error)
			})
		})
	}
	const chunkSize = 10 * 1024 * 1024 //10mb
	const getFileMd5 = (file, callback) => {
		const blobSlice = File.prototype.slice || File.prototype.mozSlice || File.prototype.webkitSlice
		const fileReader = new FileReader()
		// 计算分片数
		const totalChunks = Math.ceil(file.size / chunkSize)
		console.log('总分片数：' + totalChunks)
		let currentChunk = 0
		const spark = new SparkMD5.ArrayBuffer()
		loadNext()
		fileReader.onload = function(e) {
			try {
				spark.append(e.target.result)
			} catch (error) {
				console.log('获取Md5错误：' + currentChunk)
			}
			if (currentChunk < totalChunks) {
				currentChunk++
				loadNext()
			} else {
				callback(spark.end(), totalChunks)
			}
		}
		fileReader.onerror = function() {
			console.warn('读取Md5失败，文件读取错误')
		}

		function loadNext() {
			const start = currentChunk * chunkSize
			const end = ((start + chunkSize) >= file.size) ? file.size : start + chunkSize
			// 注意这里的 fileRaw
			fileReader.readAsArrayBuffer(blobSlice.call(file, start, end))
		}
	}
	/**
	 * 检查分片上传进度
	 */
	const checkChunkUploadProgress = (item) => {
		return p => {
			item.progress = parseInt(String((p.loaded / p.total) * 100))
			console.log("进度：", uploadFileList.value[currentFileIndex].uploadProgress)
			updateChunkUploadStatus(item)
		}
	}
	const updateChunkUploadStatus = (item) => {
		let status = FileStatus.uploading
		let progressStatus = 'normal'
		if (item.progress >= 100) {
			status = FileStatus.success
			progressStatus = 'success'
		}
		let chunkIndex = item.chunkNumber - 1
		let currentChunk = uploadFileList.value[currentFileIndex].chunkList[chunkIndex]
		// 修改状态
		currentChunk.status = status
		currentChunk.progressStatus = progressStatus
		// 更新状态
		uploadFileList.value[currentFileIndex].chunkList.chunkIndex = currentChunk
		// this.$set(this.uploadFileList[currentFileIndex].chunkList, chunkIndex, currentChunk)
		// 获取文件上传进度
		getCurrentFileProgress()
	}
	const getCurrentFileProgress = () => {
		const currentFile = uploadFileList.value[currentFileIndex]
		if (!currentFile || !currentFile.chunkList) {
			return
		}
		const chunkList = currentFile.chunkList
		const uploadedSize = chunkList.map((item) => item.chunk.file.size * item.progress).reduce((acc, cur) => acc +
			cur)
		// 计算方式：已上传大小 / 文件总大小
		let progress = parseInt((uploadedSize / currentFile.size).toFixed(2))
		// debugger
		currentFile.uploadProgress = progress
		uploadFileList.value.currentFileIndex = currentFile
		// this.$set(this.uploadFileList, currentFileIndex, currentFile)
	}
</script>
<style scoped>
	.container {
		width: 750px;
		margin: 0 auto;
	}

	.file-list-wrapper {
		margin-top: 20px;
	}

	h2 {
		text-align: center;
	}

	.file-info-item {

		margin: 0 10px;
	}

	.upload-file-item {
		display: flex;
	}

	.file-progress {
		display: flex;
		align-items: center;
	}

	.file-progress-value {
		width: 150px;
	}

	.file-name {
		width: 250px;
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
	}

	.file-size {
		width: 100px;
		margin-left: 60px;
	}

	.uploader-example {
		width: 880px;
		padding: 15px;
		margin: 40px auto 0;
		font-size: 12px;
		box-shadow: 0 0 10px rgba(0, 0, 0, .4);
	}

	.uploader-example .uploader-btn {
		margin-right: 4px;
	}

	.uploader-example .uploader-list {
		max-height: 440px;
		overflow: auto;
		overflow-x: hidden;
		overflow-y: auto;
	}
</style>