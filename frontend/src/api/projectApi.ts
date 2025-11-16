import api from './axios'

export interface ProjectResponse {
  id: number
  name: string
  description?: string
  status: string
  priority: string
  clientId?: number
  clientName?: string
  managerId?: number
  managerName?: string
  deadline?: string
  createdById?: number
  createdByName?: string
  memberIds?: number[]
  createdAt: string
  updatedAt: string
}

export interface ProjectRequest {
  name: string
  description?: string
  status?: string
  priority?: string
  clientId?: number
  managerId?: number
  deadline?: string
  memberIds?: number[]
}

export const projectApi = {
  getAll: async (): Promise<ProjectResponse[]> => {
    const response = await api.get<ProjectResponse[]>('/projects')
    return response.data
  },

  getById: async (id: number): Promise<ProjectResponse> => {
    const response = await api.get<ProjectResponse>(`/projects/${id}`)
    return response.data
  },

  create: async (data: ProjectRequest): Promise<ProjectResponse> => {
    const response = await api.post<ProjectResponse>('/projects', data)
    return response.data
  },

  update: async (id: number, data: ProjectRequest): Promise<ProjectResponse> => {
    const response = await api.put<ProjectResponse>(`/projects/${id}`, data)
    return response.data
  },

  delete: async (id: number): Promise<void> => {
    await api.delete(`/projects/${id}`)
  },
}

