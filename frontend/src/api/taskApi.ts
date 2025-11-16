import api from './axios'

export interface TaskResponse {
  id: number
  projectId: number
  projectName: string
  title: string
  description?: string
  status: string
  priority: string
  assigneeId?: number
  assigneeName?: string
  dueDate?: string
  parentTaskId?: number
  createdById?: number
  createdByName?: string
  createdAt: string
  updatedAt: string
}

export interface TaskRequest {
  projectId: number
  title: string
  description?: string
  status?: string
  priority?: string
  assigneeId?: number
  dueDate?: string
  parentTaskId?: number
}

export const taskApi = {
  getAll: async (): Promise<TaskResponse[]> => {
    const response = await api.get<TaskResponse[]>('/tasks')
    return response.data
  },

  getByProject: async (projectId: number): Promise<TaskResponse[]> => {
    const response = await api.get<TaskResponse[]>(`/tasks/project/${projectId}`)
    return response.data
  },

  getById: async (id: number): Promise<TaskResponse> => {
    const response = await api.get<TaskResponse>(`/tasks/${id}`)
    return response.data
  },

  create: async (data: TaskRequest): Promise<TaskResponse> => {
    const response = await api.post<TaskResponse>('/tasks', data)
    return response.data
  },

  update: async (id: number, data: TaskRequest): Promise<TaskResponse> => {
    const response = await api.put<TaskResponse>(`/tasks/${id}`, data)
    return response.data
  },

  delete: async (id: number): Promise<void> => {
    await api.delete(`/tasks/${id}`)
  },
}

