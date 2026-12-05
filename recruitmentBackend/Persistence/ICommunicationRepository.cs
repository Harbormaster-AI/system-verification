using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface ICommunicationRepository
{
    Task<Communication?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Communication>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Communication communication, CancellationToken cancellationToken);
    Task UpdateAsync(Communication communication, CancellationToken cancellationToken);
    Task DeleteAsync(Communication communication, CancellationToken cancellationToken);


}
